# AGWANDA AI FOOTBALL ANALYST ELITE — Phase 1

Cloud-ready starter repository for the Android + Python project.

## Included
- FastAPI API foundation with `/health`, `/api/v1/system/status`, and a clearly marked competitions placeholder.
- Environment-based settings; no real secrets.
- PostgreSQL and Redis Docker Compose services.
- Backend Dockerfile and starter CI test workflow.
- Kotlin + Jetpack Compose Android shell with black/red branding.
- Backend tests and architecture documentation.

## Honest implementation status
This is a Phase 1 scaffold. It is not yet deployed to a cloud account and does not yet ingest live fixtures/odds, authenticate users, or generate predictions. Those require subsequent implementation and connected accounts/providers.

## Run backend locally
1. `cp .env.example .env`
2. `docker compose up -d db redis`
3. Create Python 3.11+ virtual environment.
4. `pip install -r backend/requirements.txt`
5. `PYTHONPATH=backend uvicorn app.main:app --app-dir backend --reload --host 0.0.0.0 --port 8000`
6. Open `http://localhost:8000/docs`

Tests: `PYTHONPATH=backend pytest backend/tests -q`

## Android
Open `android/` in Android Studio and sync Gradle. Generate the Gradle wrapper from Android Studio or an installed Gradle distribution; a wrapper JAR is not fabricated in this starter.

## Cloud deployment
Build `backend/Dockerfile` on a container host. Configure `DATABASE_URL`, `REDIS_URL`, `APP_ENV`, and `CORS_ORIGINS` as environment variables. Use managed PostgreSQL/Redis. Never commit `.env` or provider keys.
