// Defines the contract for project management operations.
package com.aqlura.companymanager.aqlflow.project.service;

import com.aqlura.companymanager.aqlflow.project.ProjectStatus;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectRequest;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectResponse;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProjectService {
    // Retrieves a page of projects matching the provided filters.
    Page<ProjectResponse> findProjects(String search, ProjectStatus status, String owner, String category, Pageable pageable);

    // Returns all projects without pagination for lighter views.
    List<ProjectResponse> findAllProjects(String search, ProjectStatus status, String owner, String category);

    // Loads a single project and raises an error if it is missing.
    ProjectResponse getProject(Long id);

    // Creates a new project from the incoming request data.
    ProjectResponse createProject(ProjectRequest request);

    // Updates an existing project with new field values.
    ProjectResponse updateProject(Long id, ProjectRequest request);

    // Deletes a project identified by its id.
    void deleteProject(Long id);

    // Summarizes project metrics for dashboards.
    ProjectSummaryResponse summarize(String search, ProjectStatus status, String owner, String category);

    // Generates a PDF document for the requested project.
    byte[] exportProjectPdf(Long id);
}
