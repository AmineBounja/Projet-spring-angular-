package com.ecommerce.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "http://localhost:4200")
public class TestController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Backend fonctionne !";
    }
    
    @PostMapping("/echo")
    public String echo(@RequestBody String message) {
        return "Reçu : " + message;
    }
}