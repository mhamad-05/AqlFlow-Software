// Implements project-related operations and business rules.
package com.aqlura.companymanager.aqlflow.project.service;

import com.aqlura.companymanager.aqlflow.project.Project;
import com.aqlura.companymanager.aqlflow.project.ProjectRepository;
import com.aqlura.companymanager.aqlflow.project.ProjectSpecifications;
import com.aqlura.companymanager.aqlflow.project.ProjectStatus;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectRequest;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectResponse;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectSummaryResponse;
import com.aqlura.companymanager.aqlflow.project.exception.ProjectNotFoundException;
import com.aqlura.companymanager.aqlflow.project.mapper.ProjectMapper;
import com.aqlura.companymanager.aqlflow.project.validator.ProjectValidator;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
// Provides the concrete behavior defined by ProjectService.
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;
    private final ProjectMapper mapper;
    private final ProjectValidator validator;
    private final ProjectPdfRenderer pdfRenderer;

    public ProjectServiceImpl(ProjectRepository repository,
                              ProjectMapper mapper,
                              ProjectValidator validator,
                              ProjectPdfRenderer pdfRenderer) {
        this.repository = repository;
        this.mapper = mapper;
        this.validator = validator;
        this.pdfRenderer = pdfRenderer;
    }

    @Override
    // Finds a page of projects by composing dynamic specifications.
    public Page<ProjectResponse> findProjects(String search, ProjectStatus status, String owner, String category, Pageable pageable) {
        Specification<Project> spec = Specification.where(ProjectSpecifications.search(search))
                .and(ProjectSpecifications.hasStatus(status))
                .and(ProjectSpecifications.ownedBy(owner))
                .and(ProjectSpecifications.belongsToCategory(category));
        return repository.findAll(spec, pageable).map(mapper::toResponse);
    }

    @Override
    // Returns all matching projects sorted by due date.
    public List<ProjectResponse> findAllProjects(String search, ProjectStatus status, String owner, String category) {
        Specification<Project> spec = Specification.where(ProjectSpecifications.search(search))
                .and(ProjectSpecifications.hasStatus(status))
                .and(ProjectSpecifications.ownedBy(owner))
                .and(ProjectSpecifications.belongsToCategory(category));
        return repository.findAll(spec).stream()
                .sorted(Comparator.comparing(Project::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    // Loads a single project and maps it to a response object.
    public ProjectResponse getProject(Long id) {
        return mapper.toResponse(loadProject(id));
    }

    @Override
    // Validates and creates a new project entry.
    public ProjectResponse createProject(ProjectRequest request) {
        validator.validate(request);
        ensureProjectCode(request);
        if (repository.existsByProjectCode(request.getProjectCode())) {
            throw new IllegalArgumentException("Project code already exists");
        }
        Project project = mapper.toEntity(request);
        Project saved = repository.save(project);
        return mapper.toResponse(saved);
    }

    @Override
    // Applies updates to an existing project while preserving unique codes.
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        validator.validate(request);
        Project existing = loadProject(id);
        if (StringUtils.hasText(request.getProjectCode()) && !request.getProjectCode().equals(existing.getProjectCode())) {
            if (repository.existsByProjectCode(request.getProjectCode())) {
                throw new IllegalArgumentException("Project code already exists");
            }
        } else {
            request.setProjectCode(existing.getProjectCode());
        }
        mapper.updateEntity(existing, request);
        return mapper.toResponse(existing);
    }

    @Override
    // Deletes the project once it is located.
    public void deleteProject(Long id) {
        Project project = loadProject(id);
        repository.delete(project);
    }

    @Override
    // Builds a dashboard summary from the filtered results.
    public ProjectSummaryResponse summarize(String search, ProjectStatus status, String owner, String category) {
        List<ProjectResponse> responses = findAllProjects(search, status, owner, category);
        long total = responses.size();
        long active = responses.stream().filter(r -> r.getStatus() == ProjectStatus.IN_PROGRESS).count();
        long completed = responses.stream().filter(r -> r.getStatus() == ProjectStatus.COMPLETED).count();
        long upcoming = responses.stream()
                .filter(r -> r.getDueDate() != null)
                .filter(r -> r.getDueDate().isAfter(LocalDate.now()))
                .count();
        return ProjectSummaryResponse.builder()
                .total(total)
                .active(active)
                .completed(completed)
                .upcoming(upcoming)
                .build();
    }

    @Override
    // Delegates PDF creation to the renderer component.
    public byte[] exportProjectPdf(Long id) {
        Project project = loadProject(id);
        return pdfRenderer.render(project);
    }

    // Retrieves a project or throws if it is missing.
    private Project loadProject(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    // Ensures a project code exists by generating one when absent.
    private void ensureProjectCode(ProjectRequest request) {
        if (!StringUtils.hasText(request.getProjectCode())) {
            String base = StringUtils.trimAllWhitespace(request.getName()).toUpperCase();
            String prefix = base.length() >= 3 ? base.substring(0, 3) : StringUtils.trimAllWhitespace(request.getOwner()).toUpperCase();
            String code = prefix + "-" + System.currentTimeMillis();
            request.setProjectCode(code);
        }
    }
}
