package com.example.service1;
 
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
@RestController
@RequestMapping("/api")
public class HelloController {
 
    // GET /api/hello  →  retourne un message
    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of(
            "message", "Bonjour depuis Service 1 !",
            "service", "service1"
        );
    }
 
    // GET /api/items  →  retourne une liste
    @GetMapping("/items")
    public List<String> getItems() {
        return List.of("item1", "item2", "item3");
    }
}