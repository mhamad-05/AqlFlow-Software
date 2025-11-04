// Converts between project entities and DTO representations.
package com.aqlura.companymanager.aqlflow.project.mapper;

import com.aqlura.companymanager.aqlflow.project.Project;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectRequest;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Optional;

@Component
// Handles simple mapping logic for project transfers.
public class ProjectMapper {

    // Builds a response DTO from a project entity.
    public ProjectResponse toResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .projectCode(project.getProjectCode())
                .name(project.getName())
                .owner(project.getOwner())
                .category(project.getCategory())
                .status(project.getStatus())
                .startDate(project.getStartDate())
                .dueDate(project.getDueDate())
                .headline(project.getHeadline())
                .description(project.getDescription())
                .progress(project.getProgress())
                .priority(project.getPriority())
                .client(project.getClient())
                .budget(project.getBudget())
                .heroImage(project.getHeroImage())
                .icon(project.getIcon())
                .accentColor(project.getAccentColor())
                .tags(Optional.ofNullable(project.getTags()).map(ArrayList::new).orElseGet(ArrayList::new))
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .build();
    }

    // Applies request values onto an existing project entity.
    public void updateEntity(Project project, ProjectRequest request) {
        project.setProjectCode(request.getProjectCode());
        project.setName(request.getName());
        project.setOwner(request.getOwner());
        project.setCategory(request.getCategory());
        project.setStatus(request.getStatus());
        project.setStartDate(request.getStartDate());
        project.setDueDate(request.getDueDate());
        project.setHeadline(request.getHeadline());
        project.setDescription(request.getDescription());
        project.setProgress(request.getProgress());
        project.setPriority(request.getPriority());
        project.setClient(request.getClient());
        project.setBudget(request.getBudget());
        project.setHeroImage(request.getHeroImage());
        project.setIcon(request.getIcon());
        project.setAccentColor(request.getAccentColor());
        project.setTags(Optional.ofNullable(request.getTags()).map(ArrayList::new).orElseGet(ArrayList::new));
    }

    // Creates a new project entity populated from the request.
    public Project toEntity(ProjectRequest request) {
        Project project = new Project();
        updateEntity(project, request);
        return project;
    }
}
