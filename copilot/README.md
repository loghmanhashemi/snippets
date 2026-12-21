# Simple Shop API

A compact online shopping backend with a product catalog, cart, checkout, and
order history. It uses in-memory storage, making it ideal for a demo or template.

## Setup

Create and activate a virtual environment, then install dependencies:

```bash
python -m venv .venv
source .venv/bin/activate
pip install -r requirements-dev.txt
```

## Run

```bash
uvicorn app.main:app --reload
```

The API is available at <http://127.0.0.1:8000>, with interactive docs at
<http://127.0.0.1:8000/docs>.

The versioned API is available under `/api/v1`:

- `GET /products` - browse the catalog
- `POST /products` - add a product
- `GET /cart` - view the cart
- `POST /cart/items` - add a product to the cart
- `POST /orders/checkout` - place an order
- `GET /orders` - view order history

## Configuration

Settings can be provided through environment variables or a `.env` file:

```dotenv
APP_NAME="My API"
APP_VERSION="1.0.0"
DEBUG=false
ENVIRONMENT="production"
CORS_ORIGINS='["https://example.com"]'
```

## Test

```bash
pytest
```
