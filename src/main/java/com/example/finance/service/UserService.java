package com.example.finance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.finance.entity.User;
import com.example.finance.exception.CustomException;
import com.example.finance.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // CREATE USER
    public User createUser(User user) {
        user.setStatus("ACTIVE"); // default
        return repo.save(user);
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // UPDATE ROLE
    public User updateRole(Long id, String role) {
        User user = repo.findById(id)
                .orElseThrow(() -> new CustomException("User not found"));

        user.setRole(role);
        return repo.save(user);
    }

    // ACTIVATE / DEACTIVATE
    public User updateStatus(Long id, String status) {
        User user = repo.findById(id)
                .orElseThrow(() -> new CustomException("User not found"));

        user.setStatus(status);
        return repo.save(user);
    }
}