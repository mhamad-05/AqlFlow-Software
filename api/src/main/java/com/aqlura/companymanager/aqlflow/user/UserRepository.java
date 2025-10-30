package com.aqlura.companymanager.aqlflow.user;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);   // ✅ Optional!
    boolean existsByEmail(String email);
}