from datetime import datetime, timezone
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from app.config import get_settings

settings = get_settings()
app = FastAPI(
    title=settings.app_name,
    version="0.1.0",
    description="Phase 1 foundation API. Live data and predictions are not enabled.",
)
app.add_middleware(
    CORSMiddleware,
    allow_origins=settings.cors_origin_list,
    allow_credentials=False,
    allow_methods=["GET", "POST", "OPTIONS"],
    allow_headers=["Authorization", "Content-Type"],
)

@app.get("/health", tags=["operations"])
async def health():
    return {
        "status": "ok",
        "service": "agwanda-api",
        "environment": settings.app_env,
        "timestamp": datetime.now(timezone.utc).isoformat(),
    }

@app.get(f"{settings.api_v1_prefix}/system/status", tags=["system"])
async def system_status():
    return {
        "product": settings.app_name,
        "phase": "Phase 1 — Foundation",
        "implementation_status": "scaffold",
        "live_data_enabled": False,
        "prediction_engine_enabled": False,
        "message": "Configure and verify football data providers before enabling live analysis.",
    }

@app.get(f"{settings.api_v1_prefix}/competitions", tags=["competitions"])
async def competitions():
    return {
        "items": [],
        "total": 0,
        "status": "not_implemented",
        "message": "Competition ingestion is planned for Phase 2.",
    }
