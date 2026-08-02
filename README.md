# FeelBit

A full-stack emotional wellness app. Log your moods with intensity and triggers, journal in rich text, review your history, visualize mood trends, and get AI-powered self-care suggestions — all in a desktop app or in the browser.

## Architecture

```
┌─────────────────────┐      ┌──────────────────────┐      ┌────────────┐
│  React 19 frontend  │─────▶│  Spring Boot 3.5     │─────▶│ PostgreSQL │
│  (Electron desktop  │ HTTP │  backend (Java 21)   │ JDBC │    16      │
│   or nginx/browser) │ JWT  │                      │      │            │
└─────────────────────┘      └──────────┬───────────┘      └────────────┘
                                        │
                                        ▼
                                Gemini API (mood
                                suggestions, optional)
```

- **Frontend** — React 19, Vite 7, Tailwind CSS 4, React Router 7, TanStack Query, Recharts, Tiptap rich-text editor. Ships as an Electron desktop app (electron-vite, system tray, secure context-isolated preload) and as a plain web build served by nginx.
- **Backend** — Spring Boot 3.5 on Java 21: REST API, JWT auth (access + refresh tokens), Spring Data JPA, Flyway migrations, Bean Validation, springdoc OpenAPI.
- **Database** — PostgreSQL 16, schema managed by Flyway (V1 schema, V2 emotion trigger).
- **AI** — Gemini generates a short empathetic suggestion from recent emotion logs; degrades gracefully to a built-in message when no API key is configured.

## Features

- Email + password registration/login with BCrypt hashing and duplicate-email protection
- JWT access tokens (15 min) with rotating refresh tokens (7 days) persisted in the database; automatic session restore on app launch
- Mood logging: 8 emotions, 1–5 intensity slider, free-text note, optional triggers (work, relationships, health, weather, finance, family, social, sleep, exercise, other)
- History page with emotion filter, sort order, and pagination
- Rich-text journal editor (Tiptap) per entry
- Mood statistics: distribution pie chart and average-intensity trend over 7/30/90 days (Recharts)
- AI self-care suggestions based on your last 5 logs
- Desktop app: system tray icon, offline window control, typed IPC bridge

## Quick start with Docker (recommended)

The whole stack — Postgres, backend, frontend — runs in containers. Only Docker is required.

```bash
git clone https://github.com/minhpham1810/feelbit.git
cd feelbit
git checkout java-electron

# optional: real secrets (defaults work for local dev)
cp /dev/null .env && cat >> .env <<'EOF'
JWT_SECRET=some-long-random-string-at-least-32-chars
GEMINI_API_KEY=your-gemini-api-key
EOF

docker compose up --build
```

Then open **http://localhost:5173** and register an account. The backend API is at http://localhost:8080, Swagger UI at http://localhost:8080/swagger-ui.html.

Useful commands:

```bash
docker compose up -d --build    # run in background
docker compose logs -f backend  # watch startup + Flyway migrations
docker compose down             # stop (data persists in the feelbit-db volume)
docker compose down -v          # stop and wipe the database
```

## Native development

For hot-reload frontend work or the Electron desktop app, run the backend stack in Docker and the frontend natively.

**1. Database + backend** (requires only Docker):

```bash
docker compose up db backend
```

**2. Frontend** (requires Node 20+):

```bash
cd frontend
npm install

# browser dev server with HMR → http://localhost:5173
npm run dev

# Electron desktop app (dev)
npm run electron:dev

# package a desktop installer (output in frontend/release/)
npm run electron:build
```

The dev frontend targets `http://localhost:8080` by default; override with `VITE_API_BASE_URL`.

**Backend without Docker** (requires JDK 21 and a local Postgres):

```bash
cd backend
DB_URL=jdbc:postgresql://localhost:5432/feelbit \
DB_USER=feelbit DB_PASSWORD=feelbit \
JWT_SECRET=dev-secret-change-me-in-production-min-32-chars \
./gradlew bootRun
```

Run tests with `./gradlew test`.

## Environment variables

| Variable | Where | Default | Purpose |
|---|---|---|---|
| `DB_URL` | backend | `jdbc:postgresql://localhost:5432/feelbit` | JDBC connection string |
| `DB_USER` / `DB_PASSWORD` | backend | `feelbit` / `feelbit` | Database credentials |
| `JWT_SECRET` | backend | dev placeholder | HMAC key for signing tokens — set a real 32+ char secret in production |
| `JWT_EXPIRATION_MS` | backend | `900000` (15 min) | Access token lifetime |
| `JWT_REFRESH_EXPIRATION_MS` | backend | `604800000` (7 days) | Refresh token lifetime |
| `GEMINI_API_KEY` | backend | empty | Enables AI suggestions; empty → built-in fallback text |
| `CORS_ORIGINS` | backend | `http://localhost:5173` | Allowed browser origins |
| `VITE_API_BASE_URL` | frontend build | `http://localhost:8080` | API origin baked into the bundle |

## API overview

All endpoints except auth and suggestions require `Authorization: Bearer <access_token>`. Base URL: `/api`.

| Method | Path | Description |
|---|---|---|
| POST | `/api/auth/register` | Create account (email, password) |
| POST | `/api/auth/login` | Log in → access + refresh tokens |
| POST | `/api/auth/refresh` | Rotate refresh token → new pair |
| POST | `/api/auth/logout` | Invalidate refresh token |
| GET/POST | `/api/emotions` | List / create emotion logs (paged) |
| GET/PUT/DELETE | `/api/emotions/{id}` | Read / update / delete one log |
| GET | `/api/emotions/stats?days=7|30|90` | Mood distribution + intensity trend |
| GET | `/api/suggestions` | AI suggestion from recent logs |

Interactive docs: Swagger UI at `/swagger-ui.html` when the backend is running.

## Project structure

```
feelbit/
├── docker-compose.yml          # full stack: db + backend + frontend
├── backend/                    # Spring Boot 3.5 (Java 21)
│   ├── Dockerfile
│   └── src/main/java/com/feelbit/backend/
│       ├── config/             # security, JWT filter, OpenAPI, Gemini, global errors
│       ├── controller/         # auth, emotions, suggestions
│       ├── dto/                # request/response records
│       ├── entity/             # User, EmotionLog, RefreshToken + enums
│       ├── exception/          # domain exceptions
│       ├── repository/         # Spring Data JPA
│       └── service/            # business logic (auth, emotion, suggestion, gemini)
│   └── src/main/resources/db/migration/  # Flyway V1, V2
├── frontend/                   # React 19 + Vite + Electron
│   ├── Dockerfile              # vite build → nginx (web build)
│   ├── nginx.conf              # SPA fallback + asset caching
│   └── src/
│       ├── pages/              # Login, Register, Home, LogEmotion, History,
│       │                       #   MoodStats, Suggestion
│       ├── components/         # Layout, ProtectedRoute, EmotionPicker, …
│       ├── context/AuthContext # session state, token refresh, restore
│       ├── api/                # typed fetch client + endpoint modules
│       └── electron/           # main process (window, tray), preload bridge
└── database/                   # reference schema (source of truth: Flyway)
```

## Branch history

- `main` — original Python/Tkinter prototype
- `java-swing` — Java Swing desktop prototype
- `java-electron` — current: Spring Boot + PostgreSQL backend, React + Electron frontend
