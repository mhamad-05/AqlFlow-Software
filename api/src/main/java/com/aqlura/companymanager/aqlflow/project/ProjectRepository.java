package com.aqlura.companymanager.aqlflow.project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long>, JpaSpecificationExecutor<Project> {
    boolean existsByProjectCode(String projectCode);
    Optional<Project> findByProjectCode(String projectCode);
}
