# Simple Shop - Go + Gin

A Go implementation of the Simple Shop storefront using the Gin web framework.
The Python project remains unchanged in the parent project.

## Run

```bash
cd go-shop
go mod tidy
go run .
```

Open <http://127.0.0.1:8080>.

## Test

```bash
go test ./...
```

## API

- `GET /api/v1/products`
- `POST /api/v1/cart/items`
- `POST /api/v1/orders/checkout`
- `GET /api/v1/orders`
- `GET /health`

The in-memory store resets whenever the server starts.
