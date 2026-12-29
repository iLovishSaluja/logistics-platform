import { useCallback, useEffect, useState } from 'react'
export const toast = (message, bad) => window.dispatchEvent(new CustomEvent('toast', { detail: { message, bad } }))
export function Toasts() {
  const [list, set] = useState([])
  useEffect(() => {
    const on = e => { const t = { ...e.detail, id: Math.random() }; set(l => [...l, t]); setTimeout(() => set(l => l.filter(x => x !== t)), 4500) }
    addEventListener('toast', on); return () => removeEventListener('toast', on)
  }, [])
  return <div className="toasts" role="status">{list.map(t => <div key={t.id} className={t.bad ? 'toast bad' : 'toast'}>{t.message}</div>)}</div>
}
export const run = async (fn, ok) => { try { const r = await fn(); if (ok) toast(ok); return r ?? true } catch (e) { toast(e.message, true); return false } }
export function useLoad(fn, deps = []) {
  const [state, set] = useState({ loading: true })
  const load = useCallback(() => fn().then(data => set({ data }), e => set({ error: e.message })), deps)
  useEffect(() => { set({ loading: true }); load() }, [load])
  return { ...state, reload: load }
}
export const State = ({ q, children }) => q.loading ? <p className="muted">Loading…</p> : q.error ? <p className="error">{q.error} <button className="link" onClick={q.reload}>Try again</button></p> : children(q.data)
export const label = k => k.replace(/([a-z])([A-Z])/g, '$1 $2').replace(/_/g, ' ').toLowerCase().replace(/^./, c => c.toUpperCase())
const show = (k, v) => v == null || v === '' ? '—' : typeof v === 'boolean' ? (v ? 'Yes' : 'No') : /At$|timestamp/.test(k) ? new Date(v).toLocaleString('en-IN') : /status|priority/i.test(k) ? <span className={'badge ' + v}>{label(String(v))}</span> : /cost|amount|revenue|charge|fee|price/i.test(k) && !isNaN(v) ? '₹' + Number(v).toLocaleString('en-IN') : String(v)
export function Table({ rows, onRow, actions, empty = 'Nothing here yet.', hide = ['id', 'customerId'] }) {
  if (!rows?.length) return <p className="empty">{empty}</p>
  const cols = Object.keys(rows[0]).filter(k => !hide.includes(k) && (rows[0][k] === null || typeof rows[0][k] !== 'object'))
  return <div className="scroll"><table><thead><tr>{cols.map(c => <th key={c}>{label(c)}</th>)}{(onRow || actions) && <th />}</tr></thead>
    <tbody>{rows.map((r, i) => <tr key={r.id || r.shipmentId || i}>{cols.map(c => <td key={c}>{show(c, r[c])}</td>)}
      {(onRow || actions) && <td className="row">{onRow && <button onClick={() => onRow(r)}>Open</button>}{actions?.(r)}</td>}</tr>)}</tbody></table></div>
}
export function Data({ value }) {
  if (Array.isArray(value)) return <Table rows={value} />
  if (!value || typeof value !== 'object') return <p>{String(value ?? '—')}</p>
  const all = Object.entries(value)
  return <><dl className="facts">{all.filter(([, v]) => v === null || typeof v !== 'object').map(([k, v]) => <div key={k}><dt>{label(k)}</dt><dd>{show(k, v)}</dd></div>)}</dl>
    {all.filter(([, v]) => v && typeof v === 'object').map(([k, v]) => <section key={k}><h3>{label(k)}</h3><Data value={v} /></section>)}</>
}
/* fields: [name, label, type or options, required] */
export function Form({ fields, submit, onSubmit, initial = {} }) {
  const [v, set] = useState(initial), [busy, setBusy] = useState(false)
  return <form className="form" onSubmit={async e => { e.preventDefault(); setBusy(true); await onSubmit(v); setBusy(false) }}>
    {fields.map(([n, text, type = 'text', req = true]) => <label key={n}>{text}
      {Array.isArray(type) ? <select required={req} value={v[n] ?? ''} onChange={e => set({ ...v, [n]: e.target.value })}><option value="">{req ? 'Choose' : 'Any'}</option>{type.map(o => <option key={o} value={o}>{label(o)}</option>)}</select>
        : <input type={type} step="any" min={type === 'number' ? 0 : undefined} required={req} value={v[n] ?? ''} onChange={e => set({ ...v, [n]: e.target.value })} />}</label>)}
    <button className="primary" disabled={busy}>{busy ? 'Please wait…' : submit}</button></form>
}
export const Panel = ({ title, children }) => <section className="panel">{title && <h2>{title}</h2>}{children}</section>
