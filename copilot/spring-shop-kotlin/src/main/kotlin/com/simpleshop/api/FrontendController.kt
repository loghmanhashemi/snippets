package com.simpleshop.api

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class FrontendController {
    @GetMapping("/")
    fun index(): String = "forward:/index.html"

    @GetMapping("/products/{id}")
    fun product(): String = "forward:/product.html"

    @GetMapping("/compare")
    fun compare(): String = "forward:/compare.html"
}
