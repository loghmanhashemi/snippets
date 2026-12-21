package com.simpleshop

import com.simpleshop.store.ShopStore
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@SpringBootTest
@AutoConfigureMockMvc
class SpringShopApplicationTests {
    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var store: ShopStore

    @BeforeEach
    fun reset() {
        store.reset()
    }

    @Test
    fun catalogAndCartWork() {
        mockMvc.perform(get("/api/v1/products"))
            .andExpect(status().isOk)
        mockMvc.perform(
            post("/api/v1/cart/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"product_id":1,"quantity":2}"""),
        ).andExpect(status().isOk)
    }

    @Test
    fun checkoutWorks() {
        mockMvc.perform(
            post("/api/v1/cart/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"product_id":2,"quantity":2}"""),
        ).andExpect(status().isOk)
        mockMvc.perform(
            post("/api/v1/orders/checkout")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """{"customer_name":"Alex Doe","email":"alex@example.com","shipping_address":"1 Shop Street"}""",
                ),
        ).andExpect(status().isCreated)
    }

    @Test
    fun storefrontPagesWork() {
        mockMvc.perform(get("/")).andExpect(status().isOk)
        mockMvc.perform(get("/products/1")).andExpect(status().isOk)
        mockMvc.perform(get("/compare?ids=1,2")).andExpect(status().isOk)
    }
}
