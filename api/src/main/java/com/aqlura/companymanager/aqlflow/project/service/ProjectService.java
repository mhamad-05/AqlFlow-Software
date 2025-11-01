package com.aqlura.companymanager.aqlflow.project.service;

import com.aqlura.companymanager.aqlflow.project.ProjectStatus;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectRequest;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectResponse;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectSummaryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProjectService {
    Page<ProjectResponse> findProjects(String search, ProjectStatus status, String owner, String category, Pageable pageable);
    List<ProjectResponse> findAllProjects(String search, ProjectStatus status, String owner, String category);
    ProjectResponse getProject(Long id);
    ProjectResponse createProject(ProjectRequest request);
    ProjectResponse updateProject(Long id, ProjectRequest request);
    void deleteProject(Long id);
    ProjectSummaryResponse summarize(String search, ProjectStatus status, String owner, String category);
    byte[] exportProjectPdf(Long id);
}
