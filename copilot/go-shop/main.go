package main

import (
	"log"
	"net/http"
	"os"
	"path/filepath"

	"github.com/gin-gonic/gin"
)

func buildRouter() *gin.Engine {
	gin.SetMode(gin.ReleaseMode)
	router := gin.New()
	router.Use(gin.Logger(), gin.Recovery())

	staticDir := filepath.Join(".", "static")
	router.Static("/static", staticDir)
	router.GET("/", func(c *gin.Context) {
		c.File(filepath.Join(staticDir, "index.html"))
	})
	router.GET("/products/:id", func(c *gin.Context) {
		c.File(filepath.Join(staticDir, "product.html"))
	})
	router.GET("/compare", func(c *gin.Context) {
		c.File(filepath.Join(staticDir, "compare.html"))
	})

	api := router.Group("/api/v1")
	api.GET("/health", health)
	api.GET("/products", listProducts)
	api.POST("/products", createProduct)
	api.GET("/products/:id", getProduct)
	api.PATCH("/products/:id", updateProduct)
	api.DELETE("/products/:id", deleteProduct)
	api.GET("/cart", getCart)
	api.POST("/cart/items", addToCart)
	api.DELETE("/cart/items/:id", removeFromCart)
	api.POST("/orders/checkout", checkout)
	api.GET("/orders", listOrders)
	api.GET("/orders/:id", getOrder)

	return router
}

func health(c *gin.Context) {
	c.JSON(http.StatusOK, gin.H{
		"status":      "ok",
		"environment": environment(),
	})
}

func environment() string {
	if value := os.Getenv("ENVIRONMENT"); value != "" {
		return value
	}
	return "development"
}

func main() {
	router := buildRouter()
	port := os.Getenv("PORT")
	if port == "" {
		port = "8080"
	}
	log.Printf("Simple Shop Go API listening on http://127.0.0.1:%s", port)
	if err := router.Run(":" + port); err != nil {
		log.Fatal(err)
	}
}
