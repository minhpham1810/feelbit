# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repo is

FeelBit is a mood-tracking web app: a Spring Boot REST API (`backend/`) backed by Postgres, and a React web frontend (`frontend/`), on branch `java-electron`. `origin/main` is an earlier JavaFX desktop prototype (MongoDB-backed) — it is not part of this branch and should not be reintroduced.

The frontend intentionally mirrors the UX of that original JavaFX app (palette, emotion set, screen layout), but there is no FXML or legacy Java source left in this branch to cross-reference — the React pages themselves (`frontend/src/pages/`) are the source of truth now.

## Commands

### Full stack (easiest)

```bash
docker compose up --build        # db :5432, backend :8080, frontend (nginx) :5173
```
Root `.env` supplies `JWT_SECRET` and `GEMINI_API_KEY` to compose (see `.env.example`).

### Backend (`backend/`)

There is **no Gradle wrapper committed under `backend/`**. Use a system Gradle 8.x + JDK 21, or Docker.

```bash
cd backend
gradle bootRun          # needs a reachable Postgres (docker compose up db)
gradle build            # compile + test
gradle test              # all tests (no test sources exist yet; deps for
                         # spring-boot-starter-test + Testcontainers are wired up)
gradle test --tests '*MoodServiceTest'    # single test class, once tests exist
gradle bootJar -x test
```
Flyway runs migrations on boot and JPA is `ddl-auto: validate` — schema changes require a new `backend/src/main/resources/db/migration/V<n>__*.sql`, never entity-only edits.

### Frontend (`frontend/`)

```bash
cd frontend
npm install
npm run dev        # Vite dev server, HMR -> http://localhost:5173
npm run build       # -> dist/
npm run preview     # preview the production build locally
```
Plain web app (no Electron/desktop packaging in this branch). No linter or test runner is configured.

## Architecture

### Backend (`feelbit`)

Package root is `feelbit` (not `org.mahj.feelbit` — the `org/mahj` nesting was dropped; `backend/build.gradle` group is `feelbit`). Package-per-feature (`auth/`, `mood/`, `suggestion/`, `security/`, `user/`); each feature package holds its `Controller`, `Service`, `Repository`, and DTO records flat, side by side (no `dto/` subfolder — request/response records live right next to the code that uses them). `SecurityConfig` and `GlobalExceptionHandler` are cross-cutting and sit in the `feelbit` root package next to `FeelBitApplication`, not in their own single-file folders.

- `auth/` + `security/` + `user/` — JWT auth. `AuthService` issues a short-lived access token (1h) and a **hashed, revocable refresh token row** in `refresh_tokens` (7d). `JwtAuthFilter` populates the SecurityContext; everything except `/api/auth/**` and `/actuator/health` requires auth (`SecurityConfig`). Identity is the **username**, not the id — services take `String username` and resolve the `User` themselves.
- `mood/` — `MoodEntry` stores `emojiScore` (1–5), a Postgres `text[]` of triggers mapped via hypersistence `ListArrayType`, and journal text. `MoodService.getOwnedEntry` is the ownership check every cross-feature read must go through (throws `SecurityException` on mismatch).
- `suggestion/` — `SuggestionService.getOrCreate` is cache-then-generate: one `Suggestion` row per mood entry; a Gemini call only happens on first request, and **any failure falls back to a canned message rather than propagating** (never let a Gemini outage break the endpoint). `GeminiClient` uses WebFlux `WebClient`; with no `GEMINI_API_KEY` the fallback path is what runs.
- `GlobalExceptionHandler` (root package) maps service exceptions to HTTP status — throw `IllegalArgumentException` / `SecurityException` from services rather than building `ResponseEntity`s.

### Frontend

- `src/lib/api.js` — the single HTTP layer. It owns the session in `localStorage` (`feelbit.auth`), and transparently retries **once** on 401 by refreshing, with a shared `refreshPromise` so concurrent 401s trigger only one refresh. Add new endpoints as methods on the exported `*Api` objects; do not call `fetch` from components.
- `src/context/AuthContext.jsx` + `components/ProtectedRoute.jsx` gate the authenticated routes in `App.jsx`. Routing uses `BrowserRouter` (`main.jsx`); `nginx.conf` has the `try_files ... /index.html` SPA fallback the container build needs for that to work.
- `components/EmotionPicker.jsx` — the six emotions are mapped **many-to-one onto the backend's 1–5 score** (sad and angry both score 1), so score→emotion is lossy; `emotionForScore` picks the first match for display. Keep this mapping in sync if the emotion set changes.

## Environment variable naming

Frontend build-time var is `VITE_API_BASE_URL` (see `frontend/.env.example`, `frontend/Dockerfile`, `src/lib/api.js`) — keep any new frontend env references consistent with that name, not `VITE_API_URL`.
