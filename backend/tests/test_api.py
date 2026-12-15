from fastapi.testclient import TestClient
from app.main import app

client = TestClient(app)

def test_health():
    r = client.get("/health")
    assert r.status_code == 200
    assert r.json()["status"] == "ok"

def test_status_is_transparent():
    body = client.get("/api/v1/system/status").json()
    assert body["live_data_enabled"] is False
    assert body["prediction_engine_enabled"] is False
    assert body["implementation_status"] == "scaffold"

def test_competitions_placeholder():
    body = client.get("/api/v1/competitions").json()
    assert body["status"] == "not_implemented"
