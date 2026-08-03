# FeelBit

A mood-tracking web app. Log your mood with an emoji, an intensity score, optional triggers and a journal note, review your history, see your mood distribution, and get an AI-generated self-care suggestion.

This branch (`spring-react`) is a refurbished rewrite of the original CSCI 205 class project: the `main` branch holds that original submission — a JavaFX desktop app with MongoDB persistence. This branch replaces that with a Spring Boot REST API, a PostgreSQL database, and a React web frontend, while keeping the original palette, emotion set, and screen layout.

## Architecture

```
┌─────────────────┐      ┌──────────────────────┐      ┌────────────┐
│  React 18       │─────▶│  Spring Boot 3.4      │─────▶│ PostgreSQL │
│  frontend       │ HTTP │  backend (Java 21)    │ JDBC │    16      │
│  (Vite, browser)│ JWT  │                       │      │            │
└─────────────────┘      └──────────┬────────────┘      └────────────┘
                                     │
                                     ▼
                             Gemini API (mood
                             suggestions, optional)
```

- **Frontend** — React 18, Vite 5, Tailwind CSS 3, React Router 6, Chart.js. Plain web app served by nginx in Docker, or by `vite dev` locally.
- **Backend** — Spring Boot 3.4 on Java 21: REST API, JWT auth (access + refresh tokens), Spring Data JPA, Flyway migrations, Bean Validation.
- **Database** — PostgreSQL 16, schema managed by Flyway (`V1__init_schema.sql`).
- **AI** — Gemini generates a short empathetic suggestion for a mood entry (cached per entry after the first request); falls back to a canned message when no API key is configured or the call fails.

## Features

- Username + email + password registration/login with BCrypt hashing
- JWT access tokens (1 hour) with rotating, hashed refresh tokens (7 days) persisted in the database; automatic session restore on app launch
- Mood logging: 6 emotions mapped onto a 1–5 intensity score, optional triggers, free-text journal note
- History page: pick a past entry from a list and read it
- Mood distribution pie chart (Chart.js)
- AI self-care suggestion per mood entry

## Quick start with Docker (recommended)

The whole stack — Postgres, backend, frontend — runs in containers. Only Docker is required.

```bash
git clone https://github.com/minhpham1810/feelbit_original.git
cd feelbit_original
git checkout spring-react

# optional: real secrets (defaults work for local dev)
cp /dev/null .env && cat >> .env <<'EOF'
JWT_SECRET=some-long-random-string-at-least-32-chars
GEMINI_API_KEY=your-gemini-api-key
EOF

docker compose up --build
```

Then open **http://localhost:5173** and register an account. The backend API is at http://localhost:8080.

Useful commands:

```bash
docker compose up -d --build    # run in background
docker compose logs -f backend  # watch startup + Flyway migrations
docker compose down             # stop (data persists in the feelbit-db volume)
docker compose down -v          # stop and wipe the database
```

## Native development

**1. Database + backend** (requires only Docker):

```bash
docker compose up db backend
```

**2. Frontend** (requires Node 20+):

```bash
cd frontend
npm install
npm run dev       # Vite dev server with HMR → http://localhost:5173
npm run build     # production build → dist/
npm run preview   # preview the production build locally
```

The dev frontend targets `http://localhost:8080` by default; override with `VITE_API_BASE_URL`.

**Backend without Docker** (requires JDK 21, Gradle, and a local Postgres — there is no Gradle wrapper committed under `backend/`):

```bash
cd backend
DB_URL=jdbc:postgresql://localhost:5432/feelbit \
DB_USER=feelbit DB_PASSWORD=feelbit \
JWT_SECRET=dev-secret-change-me-in-production-min-32-chars \
gradle bootRun
```

Run tests with `gradle test`.

## Environment variables

| Variable | Where | Default | Purpose |
|---|---|---|---|
| `DB_URL` | backend | `jdbc:postgresql://localhost:5432/feelbit` | JDBC connection string |
| `DB_USER` / `DB_PASSWORD` | backend | `feelbit` / `feelbit` | Database credentials |
| `JWT_SECRET` | backend | dev placeholder | HMAC key for signing tokens — set a real 32+ char secret in production |
| `GEMINI_API_KEY` | backend | empty | Enables AI suggestions; empty → built-in fallback text |
| `GEMINI_MODEL` | backend | `gemini-flash-latest` | Gemini model id to call; the `-latest` alias tracks Google's current flash model so it doesn't break when older dated models are retired |
| `CORS_ORIGINS` | backend | `http://localhost:5173` | Allowed browser origins |
| `VITE_API_BASE_URL` | frontend build | `http://localhost:8080` | API origin baked into the bundle |

Access/refresh token lifetimes are configured in `backend/src/main/resources/application.yml` (`app.jwt.access-token-expiration-ms` / `refresh-token-expiration-ms`), not via environment variables.

## API overview

All endpoints except `/api/auth/**` and `/actuator/health` require `Authorization: Bearer <access_token>`. Base URL: `/api`.

| Method | Path | Description |
|---|---|---|
| POST | `/api/auth/register` | Create account (username, email, password) |
| POST | `/api/auth/login` | Log in → access + refresh tokens |
| POST | `/api/auth/refresh` | Rotate refresh token → new pair |
| POST | `/api/auth/logout` | Invalidate refresh token |
| POST | `/api/moods` | Create a mood entry |
| GET | `/api/moods?page=&size=` | Paged mood history |
| GET | `/api/moods/stats` | Mood score distribution |
| POST | `/api/suggestions/mood/{entryId}` | Get (or generate) an AI suggestion for an entry |

## Project structure

```
feelbit/
├── docker-compose.yml          # full stack: db + backend + frontend
├── backend/                    # Spring Boot 3.4 (Java 21)
│   ├── Dockerfile
│   └── src/main/java/feelbit/
│       ├── SecurityConfig.java, GlobalExceptionHandler.java  # cross-cutting
│       ├── auth/                 # AuthController, AuthService, request/response records
│       ├── security/             # JwtAuthFilter, JwtService
│       ├── user/                 # User, RefreshToken, repositories
│       ├── mood/                 # MoodController, MoodService, MoodEntry, request/response records
│       └── suggestion/           # SuggestionController, SuggestionService, GeminiClient
│   └── src/main/resources/db/migration/  # Flyway (V1)
├── frontend/                   # React 18 + Vite
│   ├── Dockerfile               # vite build → nginx (web build)
│   ├── nginx.conf               # SPA fallback + asset caching
│   └── src/
│       ├── pages/                # Login, Register, Home, LogEmotion, History,
│       │                         #   MoodStats, Suggestion
│       ├── components/           # Layout, ProtectedRoute, EmotionPicker, …
│       ├── context/AuthContext.jsx  # session state, token refresh, restore
│       └── lib/api.js            # fetch client + endpoint modules
```

## Branch history

- `main` — the original CSCI 205 class submission: a JavaFX desktop app with MongoDB persistence. Unrelated to the stack described in this README.
- `spring-react` — current: this refurbished rewrite (Spring Boot + PostgreSQL backend, React web frontend). Superseded the `java-electron` branch, which packaged the React frontend as an Electron desktop app before that layer was dropped in favor of a plain web app.
