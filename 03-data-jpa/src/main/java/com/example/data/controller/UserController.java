package com.example.data.controller;

import com.example.data.entity.User;
import com.example.data.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<User> all(){ return repo.findAll(); }

    @PostMapping
    public User create(@RequestBody User u){ return repo.save(u); }

    @GetMapping("/{id}")
    public ResponseEntity<User> byId(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
