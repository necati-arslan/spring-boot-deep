package com.example.testapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/echo")
public class EchoController {
    @GetMapping
    public ResponseEntity<String> echo(@RequestParam(defaultValue = "hi") String q){
        return ResponseEntity.ok(q);
    }
}
