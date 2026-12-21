import pytest
from fastapi.testclient import TestClient

from app.core.store import reset_store
from app.main import app


@pytest.fixture
def client() -> TestClient:
    reset_store()
    return TestClient(app)


def test_root(client: TestClient) -> None:
    response = client.get("/")

    assert response.status_code == 200
    assert "text/html" in response.headers["content-type"]
    assert "Simple Shop" in response.text


def test_health(client: TestClient) -> None:
    response = client.get("/health")

    assert response.status_code == 200
    assert response.json() == {"status": "ok", "environment": "development"}


def test_catalog_and_cart(client: TestClient) -> None:
    catalog = client.get("/api/v1/products")
    assert catalog.status_code == 200
    assert len(catalog.json()) == 13
    assert catalog.json()[0]["specifications"]["Battery"] == "Up to 30 hours"
    assert catalog.json()[0]["long_description"]

    response = client.post(
        "/api/v1/cart/items",
        json={"product_id": 1, "quantity": 2},
    )

    assert response.status_code == 200
    assert response.json()["total"] == 159.98
    assert response.json()["items"][0]["quantity"] == 2


def test_checkout_and_stock(client: TestClient) -> None:
    client.post("/api/v1/cart/items", json={"product_id": 2, "quantity": 2})
    response = client.post(
        "/api/v1/orders/checkout",
        json={
            "customer_name": "Alex Doe",
            "email": "alex@example.com",
            "shipping_address": "1 Shop Street",
        },
    )

    assert response.status_code == 201
    assert response.json()["status"] == "confirmed"
    assert response.json()["total"] == 39.98
    assert client.get("/api/v1/cart").json()["items"] == []

    product = client.get("/api/v1/products/2").json()
    assert product["stock"] == 23


def test_validation_and_missing_product(client: TestClient) -> None:
    invalid = client.post(
        "/api/v1/cart/items",
        json={"product_id": 999, "quantity": 1},
    )
    assert invalid.status_code == 404

    invalid_payload = client.post(
        "/api/v1/products",
        json={"name": "", "price": 0, "stock": -1},
    )
    assert invalid_payload.status_code == 422


def test_product_detail_page(client: TestClient) -> None:
    response = client.get("/products/1")

    assert response.status_code == 200
    assert "text/html" in response.headers["content-type"]
    assert "product.js" in response.text


def test_compare_page(client: TestClient) -> None:
    response = client.get("/compare")

    assert response.status_code == 200
    assert "text/html" in response.headers["content-type"]
    assert "compare.js" in response.text
