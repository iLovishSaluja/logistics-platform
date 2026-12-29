const BASE = import.meta.env.VITE_API_URL || ''
export const session = {
  get: () => JSON.parse(sessionStorage.getItem('nf') || 'null'),
  set: v => v ? sessionStorage.setItem('nf', JSON.stringify(v)) : sessionStorage.removeItem('nf')
}
export async function api(path, { method = 'GET', body, query, blob } = {}) {
  const q = new URLSearchParams(Object.entries(query || {}).filter(([, v]) => v !== '' && v != null)).toString()
  const token = session.get()?.accessToken
  const res = await fetch(BASE + path + (q ? '?' + q : ''), {
    method,
    credentials: 'omit', // use only the Bearer token, never the Google login cookie
    headers: { ...(body && { 'Content-Type': 'application/json' }), ...(token && { Authorization: 'Bearer ' + token }) },
    body: body && JSON.stringify(body)
  }).catch(() => { throw new Error('Cannot reach the server. Check that the backend is running.') })
  if (res.status === 401 && token) { session.set(null); location.reload() }
  if (!res.ok) {
    const e = await res.json().catch(() => ({}))
    // Name the fields that failed validation, when the backend lists them
    const fields = Object.entries(e.errors || e.validationErrors || e.details || {}).map(([k, v]) => `${k}: ${v}`).join('; ')
    throw new Error(fields || e.message || `Request failed (${res.status})`)
  }
  if (blob) return res.blob()
  const text = await res.text()
  try { return text ? JSON.parse(text) : null } catch { return text }
}
