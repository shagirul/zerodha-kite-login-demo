# Frontend (React + Vite)
Minimal UI for login/logout flow against the Spring Boot backend.

## Run
```bash
npm i
npm run dev
# open http://localhost:5173
```

Buttons:
- **Login with Kite** → hits backend /kite/login
- **Logout (clear app token)** → backend /kite/logout
- **Test Protected API** → backend /api/protected; shows relink link on 401
- **Refresh Session** → reloads /api/session

Optional: copy `.env.example` to `.env` to point to a different backend via `VITE_API_BASE`.
