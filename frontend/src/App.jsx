import React, { useEffect, useState } from 'react'

const API_BASE = import.meta.env.VITE_API_BASE || 'http://localhost:8080'

export default function App() {
  const [session, setSession] = useState({ linked: false, expired: false, loginUrl: '', redirectUrl: '' })
  const [msg, setMsg] = useState('')

  const loadSession = async () => {
    setMsg('')
    const res = await fetch(`${API_BASE}/api/session`, { credentials: 'include' })
    const data = await res.json()
    setSession(data)
  }

  useEffect(() => { loadSession() }, [])

  const doLogin = () => {
    if (session.loginUrl) window.location.href = session.loginUrl
    else window.location.href = `${API_BASE}/kite/login`
  }

  const doLogout = async () => {
    setMsg('')
    await fetch(`${API_BASE}/kite/logout`, { method: 'POST' })
    await loadSession()
    setMsg('Logged out (app token cleared).')
  }

  const callProtected = async () => {
    setMsg('')
    const res = await fetch(`${API_BASE}/api/protected`)
    if (res.ok) {
      const data = await res.json()
      setMsg(`Protected OK: ${data.message}`)
    } else {
      let relinkUrl = ''
      try {
        const data = await res.json()
        if (data.relink && data.loginUrl) relinkUrl = data.loginUrl
      } catch {}
      setMsg('Session expired / not linked.')
      if (relinkUrl) setSession(s => ({ ...s, loginUrl: relinkUrl, linked: false, expired: true }))
    }
  }

  return (
    <div style={{ fontFamily: 'system-ui, sans-serif', padding: 24 }}>
      <h2>Kite Login Demo (React)</h2>
      <div style={{ padding: 12, border: '1px solid #ccc', borderRadius: 8, marginBottom: 12 }}>
        <div><b>Linked:</b> {String(session.linked)}</div>
        <div><b>Expired:</b> {String(session.expired)}</div>
        <div><b>Callback URL:</b> {session.redirectUrl || 'http://localhost:8080/kite/callback'}</div>
      </div>

      <div style={{ display: 'flex', gap: 12, flexWrap: 'wrap' }}>
        <button onClick={doLogin}>Login with Kite</button>
        <button onClick={doLogout}>Logout (clear app token)</button>
        <button onClick={callProtected}>Test Protected API</button>
        <button onClick={loadSession}>Refresh Session</button>
      </div>

      {(session.expired || !session.linked) && session.loginUrl && (
        <div style={{ marginTop: 16 }}>
          <a href={session.loginUrl}>Re-link Zerodha (Login)</a>
        </div>
      )}

      {msg && <p style={{ marginTop: 16 }}>{msg}</p>}
    </div>
  )
}
