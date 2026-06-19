def test_login_returns_token(client):
    response = client.post("/api/v1/auth/login", json={"username": "admin", "password": "admin"})

    assert response.status_code == 200
    assert response.json()["tokenType"] == "Bearer"
    assert response.json()["expiresInMinutes"] == 60


def test_login_rejects_invalid_credentials(client):
    response = client.post("/api/v1/auth/login", json={"username": "admin", "password": "bad"})

    assert response.status_code == 401


def test_protected_endpoint_requires_token(client):
    response = client.get("/api/v1/books")

    assert response.status_code == 401
