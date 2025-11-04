// Provides persistence utilities for user records.
package com.aqlura.companymanager.aqlflow.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Finds a user by email if present.
    Optional<User> findByEmail(String email);

    // Checks if an email address already exists in the database.
    boolean existsByEmail(String email);
}