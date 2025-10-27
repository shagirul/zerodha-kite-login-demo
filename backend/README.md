# Backend (Spring Boot)
Spring Boot service for Zerodha Kite Connect login/logout with session-expiry handling.

## Run
```bash
export KITE_API_KEY=your_api_key
export KITE_API_SECRET=your_api_secret
export KITE_REDIRECT_URL=http://localhost:8080/kite/callback
mvn spring-boot:run
```

## Endpoints
- `GET /kite/login` → redirect to Zerodha login
- `GET /kite/callback` → token exchange + store
- `POST /kite/logout` → clear token locally
- `GET /api/session` → `{ linked, expired, loginUrl, redirectUrl }`
- `GET /api/protected` → 200 if token OK; **401** with `{ relink: true, loginUrl }` otherwise
