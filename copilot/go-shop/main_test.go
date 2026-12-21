package main

import (
	"bytes"
	"encoding/json"
	"net/http"
	"net/http/httptest"
	"testing"
)

func performRequest(method, path, body string) *httptest.ResponseRecorder {
	request := httptest.NewRequest(method, path, bytes.NewBufferString(body))
	request.Header.Set("Content-Type", "application/json")
	response := httptest.NewRecorder()
	buildRouter().ServeHTTP(response, request)
	return response
}

func TestCatalogAndCart(t *testing.T) {
	resetStore()
	response := performRequest(http.MethodGet, "/api/v1/products", "")
	if response.Code != http.StatusOK {
		t.Fatalf("expected 200, got %d", response.Code)
	}
	var products []Product
	if err := json.Unmarshal(response.Body.Bytes(), &products); err != nil {
		t.Fatal(err)
	}
	if len(products) != 13 {
		t.Fatalf("expected 13 products, got %d", len(products))
	}

	response = performRequest(http.MethodPost, "/api/v1/cart/items", `{"product_id":1,"quantity":2}`)
	if response.Code != http.StatusOK {
		t.Fatalf("expected cart 200, got %d: %s", response.Code, response.Body.String())
	}
	var cart CartResponse
	if err := json.Unmarshal(response.Body.Bytes(), &cart); err != nil {
		t.Fatal(err)
	}
	if cart.Total != 159.98 {
		t.Fatalf("expected total 159.98, got %.2f", cart.Total)
	}
}

func TestCheckout(t *testing.T) {
	resetStore()
	performRequest(http.MethodPost, "/api/v1/cart/items", `{"product_id":2,"quantity":2}`)
	response := performRequest(http.MethodPost, "/api/v1/orders/checkout", `{"customer_name":"Alex Doe","email":"alex@example.com","shipping_address":"1 Shop Street"}`)
	if response.Code != http.StatusCreated {
		t.Fatalf("expected 201, got %d: %s", response.Code, response.Body.String())
	}
	var order OrderResponse
	if err := json.Unmarshal(response.Body.Bytes(), &order); err != nil {
		t.Fatal(err)
	}
	if order.Status != "confirmed" || order.Total != 39.98 {
		t.Fatalf("unexpected order: %+v", order)
	}
}

func TestPages(t *testing.T) {
	for _, path := range []string{"/", "/products/1", "/compare?ids=1,2"} {
		response := performRequest(http.MethodGet, path, "")
		if response.Code != http.StatusOK {
			t.Errorf("%s returned %d", path, response.Code)
		}
	}
}
