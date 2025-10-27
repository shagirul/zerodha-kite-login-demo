# Kite Connect Full-Stack Starter
_Minimal Zerodha Kite Connect login/logout with React (Vite) + Spring Boot. Handles session expiry and prompts re-link on 401._

**Features**
- 🔐 Login flow via `GET /kite/login` → `GET /kite/callback`
- 🚪 Logout (app-side) via `POST /kite/logout` (clears stored token)
- 🩺 Session probe `GET /api/session` for UI state
- 🛡️ Protected API `GET /api/protected` → returns **401** with `{ relink: true, loginUrl }` when expired/not linked
- 🌐 CORS enabled for local Vite (`http://localhost:5173`)
- 🧼 No secrets in FE; tokens stay on server

## Stack
- **Backend:** Java 17, Spring Boot 3.x, Kite Connect Java SDK
- **Frontend:** React 18, Vite

## Repo layout
```
.
├─ backend/   # Spring Boot app
└─ frontend/  # React (Vite) app
```

## Prereqs
- Zerodha **Kite Connect** app with **Redirect URL** = `http://localhost:8080/kite/callback`
- Java 17+, Maven 3.8+, Node 18+

## Run (local)
### 1) Backend
```bash
cd backend
export KITE_API_KEY=your_api_key
export KITE_API_SECRET=your_api_secret
export KITE_REDIRECT_URL=http://localhost:8080/kite/callback
mvn spring-boot:run
```

### 2) Frontend
```bash
cd frontend
npm i
npm run dev
# open http://localhost:5173
```

## Usage
1. Click **Login with Kite** in the UI → complete login + 2FA → backend `/kite/callback` stores token.
2. Click **Test Protected API**:
   - ✅ If token valid → success message.
   - ❌ If expired/not linked → backend returns 401 with `{ relink: true, loginUrl }`; UI shows **Re-link Zerodha** link.
3. Click **Logout (clear app token)** to invalidate locally and test 401 → relink flow.

## Environment tips
- **Never commit secrets.** Use env vars or an ignored `application-local.yml`.
- Redirect URL **must match exactly** what’s in the Kite console.

## Common gotchas
- Login URL shows `api_key=your_api_key` → env vars weren’t set in backend shell.
- 404 on callback → path mismatch (`/kite/callback`) between code and console.
- Works today, fails tomorrow → tokens expire daily; re-login is expected.

## License
MIT
