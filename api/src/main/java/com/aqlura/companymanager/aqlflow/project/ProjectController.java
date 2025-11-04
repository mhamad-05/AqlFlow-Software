// Exposes REST endpoints for managing projects.
package com.aqlura.companymanager.aqlflow.project;

import com.aqlura.companymanager.aqlflow.project.ProjectStatus;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectRequest;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectResponse;
import com.aqlura.companymanager.aqlflow.project.dto.ProjectSummaryResponse;
import com.aqlura.companymanager.aqlflow.project.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
@Validated
// Delegates project operations to the service layer.
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping
    // Returns projects filtered and optionally sorted by request parameters.
    public List<ProjectResponse> listProjects(@RequestParam(value = "search", required = false) String search,
                                              @RequestParam(value = "status", required = false) ProjectStatus status,
                                              @RequestParam(value = "owner", required = false) String owner,
                                              @RequestParam(value = "category", required = false) String category,
                                              @RequestParam(value = "sort", required = false, defaultValue = "dueDate") String sort) {
        List<ProjectResponse> projects = service.findAllProjects(search, status, owner, category);
        if ("progress".equalsIgnoreCase(sort)) {
            projects.sort((a, b) -> Integer.compare(b.getProgress() != null ? b.getProgress() : 0,
                    a.getProgress() != null ? a.getProgress() : 0));
        } else if ("title".equalsIgnoreCase(sort)) {
            projects.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        }
        return projects;
    }

    @GetMapping("/paged")
    // Provides a paginated view of projects for large result sets.
    public Page<ProjectResponse> listProjectsPaged(@RequestParam(value = "search", required = false) String search,
                                                   @RequestParam(value = "status", required = false) ProjectStatus status,
                                                   @RequestParam(value = "owner", required = false) String owner,
                                                   @RequestParam(value = "category", required = false) String category,
                                                   @RequestParam(value = "page", defaultValue = "0") int page,
                                                   @RequestParam(value = "size", defaultValue = "20") int size,
                                                   @RequestParam(value = "sort", defaultValue = "dueDate,asc") String sort) {
        String[] parts = sort.split(",");
        String field = parts[0];
        Sort.Direction direction = parts.length > 1 && "desc".equalsIgnoreCase(parts[1])
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;
        Sort sortSpec = Sort.by(new Sort.Order(direction, field));
        Pageable pageable = PageRequest.of(page, size, sortSpec);
        return service.findProjects(search, status, owner, category, pageable);
    }

    @GetMapping("/summary")
    // Summarizes progress metrics for dashboards.
    public ProjectSummaryResponse getSummary(@RequestParam(value = "search", required = false) String search,
                                             @RequestParam(value = "status", required = false) ProjectStatus status,
                                             @RequestParam(value = "owner", required = false) String owner,
                                             @RequestParam(value = "category", required = false) String category) {
        return service.summarize(search, status, owner, category);
    }

    @GetMapping("/{id}")
    // Retrieves a single project by identifier.
    public ProjectResponse getProject(@PathVariable Long id) {
        return service.getProject(id);
    }

    @PostMapping
    // Creates a project and returns its representation with a 201 status.
    public ResponseEntity<ProjectResponse> create(@Valid @RequestBody ProjectRequest request) {
        ProjectResponse created = service.createProject(request);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    // Updates an existing project using the provided payload.
    public ProjectResponse update(@PathVariable Long id, @Valid @RequestBody ProjectRequest request) {
        return service.updateProject(id, request);
    }

    @DeleteMapping("/{id}")
    // Removes a project when it is no longer needed.
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/{id}/export", produces = MediaType.APPLICATION_PDF_VALUE)
    // Generates a PDF export for the requested project.
    public ResponseEntity<byte[]> export(@PathVariable Long id) {
        byte[] pdf = service.exportProjectPdf(id);
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=project-" + id + ".pdf");
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
