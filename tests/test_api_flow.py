def test_crud_search_borrow_and_return_flow(client, auth_headers):
    user = client.post(
        "/api/v1/users",
        headers=auth_headers,
        json={"nombre": "Ana Gomez", "email": "ana.gomez@example.com"},
    )
    assert user.status_code == 201
    user_id = user.json()["id"]

    author = client.post(
        "/api/v1/authors",
        headers=auth_headers,
        json={"nombre": "Gabriel Garcia Marquez", "fechaNacimiento": "06/03/1927"},
    )
    assert author.status_code == 201
    assert author.json()["fechaNacimiento"] == "06/03/1927"
    author_id = author.json()["id"]

    book = client.post(
        "/api/v1/books",
        headers=auth_headers,
        json={"titulo": "Cien anos de soledad", "anioPublicacion": 1967, "autorId": author_id},
    )
    assert book.status_code == 201
    book_id = book.json()["id"]
    assert book.json()["disponible"] is True

    found = client.get("/api/v1/books/search?title=Cien&author=Gabriel&year=1967", headers=auth_headers)
    assert found.status_code == 200
    assert found.json()[0]["id"] == book_id

    borrowed = client.post(f"/api/v1/books/{book_id}/borrow", headers=auth_headers, json={"userId": user_id})
    assert borrowed.status_code == 200
    assert borrowed.json()["disponible"] is False
    assert borrowed.json()["usuarioPrestadoId"] == user_id

    conflict = client.post(f"/api/v1/books/{book_id}/borrow", headers=auth_headers, json={"userId": user_id})
    assert conflict.status_code == 409

    returned = client.post(f"/api/v1/books/{book_id}/return", headers=auth_headers)
    assert returned.status_code == 200
    assert returned.json()["disponible"] is True

    return_conflict = client.post(f"/api/v1/books/{book_id}/return", headers=auth_headers)
    assert return_conflict.status_code == 409


def test_duplicate_email_returns_conflict(client, auth_headers):
    payload = {"nombre": "Ana", "email": "ana@example.com"}
    assert client.post("/api/v1/users", headers=auth_headers, json=payload).status_code == 201

    response = client.post("/api/v1/users", headers=auth_headers, json=payload)

    assert response.status_code == 409


def test_missing_entity_returns_404(client, auth_headers):
    response = client.get("/api/v1/books/999", headers=auth_headers)

    assert response.status_code == 404


def test_invalid_date_returns_400(client, auth_headers):
    response = client.post(
        "/api/v1/authors",
        headers=auth_headers,
        json={"nombre": "Author", "fechaNacimiento": "1927-03-06"},
    )

    assert response.status_code == 400
