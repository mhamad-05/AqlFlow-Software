package com.aqlura.companymanager.aqlflow.user;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserRepository repo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserController(UserRepository repo) {
        this.repo = repo;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // 🧾 Create user (register)
    @PostMapping
    public  User create(@Valid @RequestBody User user){
        return  repo.save(user);
    }



}
