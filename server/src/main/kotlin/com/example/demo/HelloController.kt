// src/main/kotlin/com/example/demo/HelloController.kt
package com.example.demo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    @GetMapping("/api/hello")
    fun hello(): Map<String, String> {
        return mapOf("message" to "Hello from Spring Boot!", "name" to "Mariia")
    }
}