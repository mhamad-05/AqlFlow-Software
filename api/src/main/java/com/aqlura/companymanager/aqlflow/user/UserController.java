// Provides basic user management endpoints.
package com.aqlura.companymanager.aqlflow.user;

import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
// Handles user CRUD actions exposed to clients.
public class UserController {

    private final UserRepository repo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserController(UserRepository repo) {
        this.repo = repo;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // Registers a new user record and returns the stored entity.
    @PostMapping
    public User create(@Valid @RequestBody User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repo.save(user);
    }



}
