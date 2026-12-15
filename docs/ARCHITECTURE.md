# Architecture — Phase 1

Android (Kotlin + Jetpack Compose) -> HTTPS/REST -> FastAPI -> future provider adapters and intelligence services -> PostgreSQL, with Redis for cache/short-lived state.

The current code only establishes the API and Android shell. Future services must preserve source provenance, timestamps, model versions and immutable prediction history.

Security: provider keys remain on the backend; Android receives public API responses only; production secrets are injected by the cloud host; restrict CORS to known origins; automated bet placement is out of scope.
