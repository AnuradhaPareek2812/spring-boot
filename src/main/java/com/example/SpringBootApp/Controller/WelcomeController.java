package com.example.SpringBootApp.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class WelcomeController {

    @GetMapping
    public ResponseEntity<String> Welcome(){
        return ResponseEntity.ok("Welcome to spring boot app ANURADHA PAREEK HOW ARE YOU I AM FINE");
    }
}
