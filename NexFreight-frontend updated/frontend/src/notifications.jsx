import { useEffect, useRef, useState } from 'react'
import { api } from './api'
import { run, toast, label } from './ui'
const BASE = '/api/customer/notifications', EVERY = 15000
/* Polls the backend, so any notification it stores appears here without frontend changes. */
export function Bell() {
  const [items, set] = useState([]), [open, setOpen] = useState(false), seen = useRef(null)
  const load = async () => {
    try {
      const list = [...await api(BASE)].sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
      if (seen.current) list.filter(n => !n.read && !seen.current.has(n.id)).forEach(n => {
        toast(n.title + ': ' + n.message)
        if (window.Notification?.permission === 'granted') try { new Notification('NexFreight: ' + n.title, { body: n.message, tag: n.id }) } catch { /* unsupported on some mobiles */ }
      })
      seen.current = new Set(list.map(n => n.id)); set(list)
    } catch { /* retried on the next poll */ }
  }
  useEffect(() => { load(); const t = setInterval(load, EVERY); return () => clearInterval(t) }, [])
  const unread = items.filter(n => !n.read).length
  const read = path => run(() => api(BASE + path, { method: 'PATCH' })).then(load)
  return <div className="bell">
    <button aria-expanded={open} onClick={() => setOpen(!open)}>Notifications{unread > 0 && <b>{unread}</b>}</button>
    {open && <div className="drop">
      <div className="row">{unread > 0 && <button className="link" onClick={() => read('/read-all')}>Mark all as read</button>}
        {window.Notification?.permission === 'default' && <button className="link" onClick={() => Notification.requestPermission().then(load)}>Turn on desktop alerts</button>}</div>
      {!items.length && <p className="empty">No notifications yet.</p>}
      {items.map(n => <button key={n.id} className={n.read ? 'note' : 'note unread'} onClick={() => !n.read && read(`/${n.id}/read`)}>
        <strong>{n.title || label(n.type || 'Update')}</strong><span>{n.message}</span>
        <small>{n.relatedTrackingNumber} {new Date(n.createdAt).toLocaleString('en-IN')}</small></button>)}
    </div>}
  </div>
}
