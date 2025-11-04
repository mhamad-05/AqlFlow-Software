// Exposes persistence operations for project entities.
package com.aqlura.companymanager.aqlflow.project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long>, JpaSpecificationExecutor<Project> {
    // Checks if a project code is already registered.
    boolean existsByProjectCode(String projectCode);

    // Fetches a project by its public code if present.
    Optional<Project> findByProjectCode(String projectCode);
}
