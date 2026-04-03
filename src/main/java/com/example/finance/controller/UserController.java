package com.example.finance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance.entity.User;
import com.example.finance.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    // CREATE USER
    @PostMapping
    public User create(@RequestBody User user) {
        return service.createUser(user);
    }

    // GET ALL USERS
    @GetMapping
    public List<User> getAll() {
        return service.getAllUsers();
    }

    // UPDATE ROLE
    @PutMapping("/{id}/role")
    public User updateRole(
        @PathVariable Long id,
        @RequestParam String role
    ) {
        return service.updateRole(id, role);
    }

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public User updateStatus(
        @PathVariable Long id,
        @RequestParam String status
    ) {
        return service.updateStatus(id, status);
    }
}
