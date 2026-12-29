import { useState } from 'react'
import { api } from './api'
import { Data, Form, Panel, State, Table, label, run, toast, useLoad } from './ui'
const STATUS = ['CREATED','CONFIRMED','PICKED_UP','IN_TRANSIT','OUT_FOR_DELIVERY','DELIVERED','FAILED_DELIVERY','PICKUP_FROM_HUB','CANCELLED','RETURNED']
const PRIORITY = ['STANDARD','EXPRESS','URGENT']
const post = (p, body) => api(p, { method: 'POST', body }), patch = (p, body, query) => api(p, { method: 'PATCH', body, query })
const Fetch = ({ path, query }) => { const q = useLoad(() => api(path, { query }), [path, JSON.stringify(query)]); return <State q={q}>{d => <Data value={d} />}</State> }

function Route({ status }) {
  const steps = STATUS.slice(0, 6), at = steps.indexOf(status)
  if (at < 0) return <p><span className={'badge ' + status}>{label(status)}</span></p>
  return <ol className="route">{steps.map((s, i) => <li key={s} className={i <= at ? 'done' : ''} aria-current={i === at ? 'step' : undefined}>{label(s)}</li>)}</ol>
}
export function Track() {
  const [result, set] = useState()
  return <Panel title="Track a shipment">
    <Form fields={[['n', 'Tracking number']]} submit="Track" onSubmit={async ({ n }) => { const r = await run(() => api(`/api/shipments/tracking/${encodeURIComponent(n.trim())}/history`)); set(r || undefined) }} />
    {result && <><Route status={result.status} /><Table rows={result.trackingHistory} hide={['performedBy']} /></>}
  </Panel>
}
async function pay(id, done) {
  const o = await post(`/api/customer/payments/shipments/${id}/order`)
  if (!window.Razorpay) await new Promise((ok, no) => { const s = document.createElement('script'); s.src = 'https://checkout.razorpay.com/v1/checkout.js'; s.onload = ok; s.onerror = () => no(new Error('Could not load Razorpay checkout.')); document.body.append(s) })
  new window.Razorpay({ key: o.razorpayKeyId, order_id: o.razorpayOrderId, name: 'NexFreight',
    handler: r => run(() => post('/api/customer/payments/verify', { razorpayOrderId: r.razorpay_order_id, razorpayPaymentId: r.razorpay_payment_id, razorpaySignature: r.razorpay_signature }), 'Payment verified').then(done) }).open()
}
function Detail({ id, role, back, changed }) {
  const q = useLoad(() => api('/api/shipments/' + id), [id]), [extra, set] = useState()
  return <Panel><button onClick={back}>Back to shipments</button><State q={q}>{s => <>
    <h2>{s.trackingNumber}</h2><Route status={s.status} />
    {role === 'CUSTOMER' && <div className="row">
      {s.paymentMethod === 'ONLINE' && s.paymentStatus !== 'PAID' && s.status !== 'CANCELLED' && <button className="primary" onClick={() => run(() => pay(id, q.reload))}>Pay now</button>}
      <button onClick={async () => set(await run(() => api('/api/invoices/shipment/' + id)) || null)}>View invoice</button>
      {['CREATED', 'CONFIRMED'].includes(s.status) && <button className="danger" onClick={() => confirm('Cancel this shipment?') && run(() => patch(`/api/shipments/${id}/cancel`), 'Shipment cancelled').then(q.reload)}>Cancel shipment</button>}</div>}
    {extra && <section><h3>Invoice</h3><Data value={extra} /></section>}
    {role === 'ADMIN' && <><h3>Assign delivery agent</h3><Form fields={[['deliveryAgentId', 'Agent ID'], ['mode', 'Type', ['assign', 'emergency-assign']]]} submit="Assign agent"
      onSubmit={({ deliveryAgentId, mode }) => run(() => mode === 'assign' ? patch(`/api/admin/shipments/${id}/assign`, undefined, { deliveryAgentId }) : patch(`/api/admin/shipments/${id}/emergency-assign`, { deliveryAgentId }), 'Agent assigned').then(q.reload)} /></>}
    <Data value={s} />
    {role === 'CUSTOMER' && s.status === 'DELIVERED' && <><h3>Rate this delivery</h3><Form fields={[['stars', 'Stars', ['1', '2', '3', '4', '5']], ['feedback', 'Feedback', 'text', false]]} submit="Send rating" onSubmit={v => run(() => post('/api/customer/ratings/' + id, { ...v, stars: +v.stars }), 'Rating sent')} /></>}
  </>}</State></Panel>
}
export function Shipments({ role }) {
  const admin = role === 'ADMIN', [filter, setFilter] = useState({}), [page, setPage] = useState(0), [open, setOpen] = useState()
  const q = useLoad(() => api(admin ? '/api/admin/shipments' : '/api/shipments/my', { query: { ...filter, page, size: 10 } }), [filter, page])
  if (open) return <Detail id={open} role={role} back={() => { setOpen(); q.reload() }} />
  const fields = [['status', 'Status', STATUS, false], ...(admin ? [['priority', 'Priority', PRIORITY, false], ['trackingNumber', 'Tracking number', 'text', false], ['customerId', 'Customer ID', 'text', false], ['agentId', 'Agent ID', 'text', false], ['hubId', 'Hub ID', 'text', false], ['fromDate', 'From', 'date', false], ['toDate', 'To', 'date', false]] : [])]
  return <Panel title={admin ? 'All shipments' : 'My shipments'}><Form fields={fields} submit="Apply filters" onSubmit={v => { setPage(0); setFilter({ ...v }) }} />
    <State q={q}>{d => <><Table rows={d.content} onRow={r => setOpen(r.id)} empty="No shipments match." />
      <div className="row pager"><button disabled={!page} onClick={() => setPage(page - 1)}>Previous</button><span>Page {page + 1} of {Math.max(d.totalPages, 1)} ({d.totalElements} shipments)</span><button disabled={page + 1 >= d.totalPages} onClick={() => setPage(page + 1)}>Next</button></div></>}</State></Panel>
}
const party = (p, who) => [['fullName', 'name'], ['phoneNumber', 'phone'], ['addressLine', 'address'], ['city', 'city'], ['state', 'state'], ['postalCode', 'postal code'], ['country', 'country']].map(([k, t]) => [p + k, `${who} ${t}`])
const group = (v, p) => Object.fromEntries(Object.entries(v).filter(([k]) => k.startsWith(p)).map(([k, x]) => [k.slice(p.length), x]))
export function Book() {
  const [done, set] = useState()
  if (done) return <Panel title="Shipment booked"><p>Tracking number <strong>{done.trackingNumber}</strong></p><p>Open My shipments to pay or follow it.</p><button className="primary" onClick={() => set()}>Book another</button></Panel>
  return <><Panel title="Estimate the price"><Form fields={[['weight', 'Weight (kg)', 'number'], ['distanceKm', 'Distance (km)', 'number'], ['priority', 'Priority', PRIORITY], ['pay', 'Payment', ['ONLINE', 'COD']]]} submit="Get estimate"
    onSubmit={v => run(async () => { const r = await post('/api/shipments/estimate', { weight: +v.weight, distanceKm: +v.distanceKm, priority: v.priority, cod: v.pay === 'COD' }); toast('Estimated price: ₹' + r.estimatedPrice) })} /></Panel>
    <Panel title="Book a shipment"><Form initial={{ 's.country': 'India', 'r.country': 'India' }} submit="Book shipment" fields={[...party('s.', 'Sender'), ...party('r.', 'Receiver'),
      ['p.weight', 'Weight (kg)', 'number'], ['p.length', 'Length (cm)', 'number'], ['p.width', 'Width (cm)', 'number'], ['p.height', 'Height (cm)', 'number'], ['p.description', 'Contents'],
      ['distanceKm', 'Distance (km)', 'number'], ['priority', 'Priority', PRIORITY], ['shipmentType', 'Shipment type', ['P2P', 'COMPANY_TO_PERSON']], ['paymentMethod', 'Payment method', ['ONLINE', 'COD']], ['paymentPayer', 'Who pays', ['SENDER', 'RECEIVER']], ['codAmount', 'COD amount (if COD)', 'number', false]]}
      onSubmit={async v => { const cod = v.paymentMethod === 'COD', r = await run(() => post('/api/shipments', { senderAddress: group(v, 's.'), receiverAddress: group(v, 'r.'), packageDetails: group(v, 'p.'), distanceKm: +v.distanceKm, priority: v.priority, shipmentType: v.shipmentType, paymentMethod: v.paymentMethod, paymentPayer: v.paymentPayer, cod, codAmount: cod ? +v.codAmount || 0 : null }), 'Shipment booked'); if (r) set(r) }} /></Panel></>
}
export const Payments = () => <Panel title="My payments"><Fetch path="/api/customer/payments/my" /></Panel>

export function Overview() {
  const [range, set] = useState()
  return <>{[['Today’s network', '/api/admin/dashboard/analytics'], ['Delivery performance', '/api/admin/shipments/analytics'], ['Revenue and COD', '/api/admin/payments/analytics']].map(([t, p]) => <Panel key={p} title={t}><Fetch path={p} /></Panel>)}
    <Panel title="Daily trends"><Form fields={[['startDate', 'From', 'date'], ['endDate', 'To', 'date']]} submit="Show trends" onSubmit={v => set({ ...v })} />{range && <Fetch path="/api/admin/analytics/date-wise-trends" query={range} />}</Panel></>
}
export function Hubs() {
  const q = useLoad(() => api('/api/admin/hubs'))
  return <><Panel title="Hubs"><State q={q}>{d => <Table rows={d} hide={[]} actions={h => h.active && <button className="danger" onClick={() => confirm(`Deactivate ${h.name}?`) && run(() => patch(`/api/admin/hubs/${h.id}/deactivate`), 'Hub deactivated').then(q.reload)}>Deactivate</button>} />}</State></Panel>
    <Panel title="Add a hub"><Form fields={[['name', 'Hub name'], ['code', 'Hub code'], ...party('a.', 'Contact')]} submit="Add hub" onSubmit={v => run(() => post('/api/admin/hubs', { name: v.name, code: v.code, address: group(v, 'a.') }), 'Hub added').then(q.reload)} /></Panel>
    <Panel title="Add staff to a hub"><Form fields={[['hub', 'Hub ID'], ['user', 'User ID'], ['kind', 'Role', ['operators', 'agents']]]} submit="Add to hub" onSubmit={v => run(() => patch(`/api/admin/hubs/${v.hub}/${v.kind}/${v.user}`), 'Staff added')} /></Panel></>
}
export function Money() {
  const q = useLoad(() => api('/api/admin/cod-settlements/pending'))
  return <><Panel title="COD waiting for settlement"><State q={q}>{d => <Table rows={d} empty="All COD is settled." actions={r => <button onClick={() => confirm(`Mark ${r.trackingNumber} as settled?`) && run(() => patch(`/api/admin/cod-settlements/${r.shipmentId}/settle`, {}), 'COD settled').then(q.reload)}>Settle</button>} />}</State></Panel>
    <Panel title="Settlement report"><Fetch path="/api/admin/cod-settlements/report" /></Panel>
    <Panel title="Refund a payment"><Form fields={[['id', 'Payment ID'], ['amount', 'Amount (₹)', 'number']]} submit="Refund" onSubmit={v => confirm(`Refund ₹${v.amount}?`) && run(() => post(`/api/admin/payments/${v.id}/refund`, { amount: +v.amount }), 'Refund started')} /></Panel></>
}
export function Pricing() {
  const [n, set] = useState(0)
  const fields = ['baseCharge', 'perKgRate', 'perKmRate', 'standardMultiplier', 'expressMultiplier', 'urgentMultiplier', 'codHandlingFee'].map(k => [k, label(k), 'number'])
  return <><Panel title="Active pricing"><Fetch key={n} path="/api/admin/pricing/active" /></Panel><Panel title="Set new pricing"><Form fields={fields} submit="Save pricing" onSubmit={v => run(() => post('/api/admin/pricing', Object.fromEntries(Object.entries(v).map(([k, x]) => [k, +x]))), 'Pricing saved').then(() => set(n + 1))} /></Panel></>
}
export const Reports = () => <><Panel title="Download a CSV report"><Form fields={[['report', 'Report', ['dashboard', 'shipments', 'payments', 'date-wise-trends', 'cod-settlements']], ['startDate', 'From', 'date', false], ['endDate', 'To', 'date', false]]} submit="Download CSV"
  onSubmit={({ report, ...query }) => run(async () => { const blob = await api(`/api/admin/reports/${report}/export`, { query, blob: true }); const a = document.createElement('a'); a.href = URL.createObjectURL(blob); a.download = report + '.csv'; a.click(); URL.revokeObjectURL(a.href) }, 'Report downloaded')} /></Panel></>
export const Ratings = () => <><Panel title="Rating summary"><Fetch path="/api/admin/ratings/statistics" /></Panel><Panel title="All ratings"><Fetch path="/api/admin/ratings" /></Panel></>

export function HubDesk() {
  const [id, set] = useState(''), [agent, setAgent] = useState('')
  const act = (action, needsAgent) => () => !id.trim() ? toast('Enter a shipment ID first.', true) : needsAgent && !agent.trim() ? toast('Enter a delivery agent ID.', true) : run(() => patch(`/api/hub/shipments/${id.trim()}/${action}`, undefined, needsAgent ? { deliveryAgentId: agent.trim() } : undefined), 'Done: ' + label(action.replace(/-/g, ' ')))
  return <><Panel title="Shipment desk"><div className="form"><label>Shipment ID<input value={id} onChange={e => set(e.target.value)} /></label><label>Delivery agent ID<input value={agent} onChange={e => setAgent(e.target.value)} /></label></div>
    <div className="row"><button className="primary" onClick={act('receive')}>Receive at hub</button><button onClick={act('dispatch')}>Dispatch</button><button onClick={act('assign', true)}>Assign</button><button onClick={act('reassign', true)}>Reassign</button><button onClick={act('retry', true)}>Retry delivery</button><button onClick={act('pickup-from-hub')}>Hold for pickup</button></div></Panel>
    <Panel title="Update status"><Form fields={[['id', 'Shipment ID'], ['status', 'New status', STATUS]]} submit="Update status" onSubmit={v => run(() => patch(`/api/shipments/${v.id}/status`, { status: v.status }), 'Status updated')} /></Panel>
    <Panel title="Automatic assignment"><div className="row">{[true, false].map(on => <button key={String(on)} onClick={() => run(() => patch('/api/hub/automatic-assignment', { enabled: on }), `Automatic assignment turned ${on ? 'on' : 'off'}`)}>Turn {on ? 'on' : 'off'}</button>)}</div></Panel></>
}
export function Deliveries() {
  const q = useLoad(() => api('/api/delivery/shipments')), [sel, set] = useState()
  const send = (path, body, ok = 'Updated') => run(() => patch(`/api/delivery/shipments/${sel.id}/${path}`, body), ok).then(q.reload)
  const row = q.data?.find(r => r.id === sel?.id) || sel
  return <><Panel title="My deliveries"><State q={q}>{d => <Table rows={d} onRow={set} empty="No shipments assigned to you." />}</State></Panel>
    {row && <Panel title={'Update ' + row.trackingNumber}><div className="row">{['accept', 'reject', 'pickup', 'in-transit', 'out-for-delivery'].map(a => <button key={a} onClick={() => send(a)}>{label(a.replace(/-/g, ' '))}</button>)}</div>
      <h3>Complete delivery</h3><Form key={'o' + row.id} fields={[['otp', 'Customer OTP']]} submit="Confirm delivery" onSubmit={v => send('deliver', v, 'Delivered')} />
      <h3>Report a failed attempt</h3><Form key={'f' + row.id} fields={[['reason', 'Reason', ['CUSTOMER_UNAVAILABLE', 'WRONG_ADDRESS', 'PHONE_UNREACHABLE', 'CUSTOMER_REFUSED', 'OTHER']], ['notes', 'Notes', 'text', false]]} submit="Report failure" onSubmit={v => send('failed-delivery', v, 'Failure recorded')} />
      <h3>Collect cash</h3><Form key={'c' + row.id} fields={[['collectedAmount', 'Amount (₹)', 'number'], ['notes', 'Notes', 'text', false]]} submit="Record collection" onSubmit={v => send('cod-collection', { ...v, collectedAmount: +v.collectedAmount }, 'Cash recorded')} /></Panel>}
    <Panel title="Cash on delivery"><Fetch path="/api/delivery/shipments/cod" /></Panel><Panel title="My performance"><Fetch path="/api/delivery/statistics" /></Panel></>
}
