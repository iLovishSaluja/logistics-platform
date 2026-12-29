import { useState } from 'react'
import { createRoot } from 'react-dom/client'
import { api, session } from './api'
import { Form, Toasts, label, run, toast } from './ui'
import { Bell } from './notifications'
import * as P from './pages'
import './styles.css'
const NAV = {
  CUSTOMER: { 'My shipments': P.Shipments, 'Book a shipment': P.Book, Track: P.Track, Payments: P.Payments },
  ADMIN: { Overview: P.Overview, Shipments: P.Shipments, Hubs: P.Hubs, Pricing: P.Pricing, 'Payments and COD': P.Money, Reports: P.Reports, Ratings: P.Ratings },
  HUB_OPERATOR: { 'Hub desk': P.HubDesk, Track: P.Track },
  DELIVERY_AGENT: { Deliveries: P.Deliveries, Track: P.Track }
}
const GOOGLE_URL = (import.meta.env.VITE_BACKEND_URL || 'http://localhost:8081') + '/oauth2/authorization/google'
/* Google sign-in returns here with the session in the URL fragment. */
const back = new URLSearchParams(location.hash.slice(1))
if (back.has('accessToken')) session.set(Object.fromEntries(back))
if (back.has('accessToken') || back.has('error')) history.replaceState(null, '', location.pathname)
if (back.has('error')) setTimeout(() => toast(back.get('error'), true), 300)

function Login({ onLogin }) {
  const [isNew, set] = useState(false)
  const go = async v => {
    const r = await run(async () => { const res = await api(isNew ? '/auth/register' : '/auth/login', { method: 'POST', body: v }); if (isNew && !res?.accessToken) set(false); return res }, isNew ? 'Account created' : undefined)
    if (r?.accessToken) { session.set(r); onLogin(r) }
  }
  return <main className="login"><section><h1>NexFreight</h1><p>Book, move and deliver every parcel from one place.</p></section>
    <div><h2>{isNew ? 'Create your account' : 'Sign in'}</h2>
      <Form key={String(isNew)} submit={isNew ? 'Create account' : 'Sign in'} onSubmit={go} fields={isNew ? [['username', 'Username'], ['email', 'Email', 'email'], ['password', 'Password', 'password']] : [['emailOrUsername', 'Email or username'], ['password', 'Password', 'password']]} />
      <button style={{ width: '100%', padding: 10, marginBottom: 8 }} onClick={() => location.assign(GOOGLE_URL)}>Continue with Google</button>
      <button className="link" onClick={() => set(!isNew)}>{isNew ? 'I already have an account' : 'Create a customer account'}</button></div></main>
}
function App() {
  const [user, setUser] = useState(session.get()), [page, setPage] = useState()
  if (!user) return <Login onLogin={setUser} />
  const nav = NAV[user.role] || {}, current = nav[page] ? page : Object.keys(nav)[0], Page = nav[current]
  return <div className="app"><aside><h1>NexFreight</h1><nav>{Object.keys(nav).map(n => <button key={n} aria-current={n === current ? 'page' : undefined} onClick={() => setPage(n)}>{n}</button>)}</nav></aside>
    <div className="main"><header><span>{user.username} <small>{label(user.role)}</small></span>
      {['CUSTOMER', 'ADMIN'].includes(user.role) && <Bell />}
      <button onClick={() => { session.set(null); setUser(null); setPage() }}>Sign out</button></header>
      <main>{Page && <Page key={current} role={user.role} />}</main></div></div>
}
createRoot(document.getElementById('root')).render(<><App /><Toasts /></>)
