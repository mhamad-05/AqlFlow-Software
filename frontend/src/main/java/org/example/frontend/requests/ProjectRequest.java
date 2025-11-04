// Encapsulates the payload sent when creating or updating projects.
package org.example.frontend.requests;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.example.frontend.model.Project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
// Data transfer object used to submit project changes.
public class ProjectRequest {
    private Long id;
    private String projectCode;
    private String name;
    private String owner;
    private String category;
    private String status;
    private LocalDate startDate;
    private LocalDate dueDate;
    private String headline;
    private String description;
    private Integer progress;
    private Integer priority;
    private String client;
    private BigDecimal budget;
    private String heroImage;
    private String icon;
    private String accentColor;
    private List<String> tags = new ArrayList<>();

    // Builds a request object from an existing project model.
    public static ProjectRequest from(Project project) {
        ProjectRequest request = new ProjectRequest();
        request.setId(project.getId());
        request.setProjectCode(project.getProjectCode());
        request.setName(project.getName());
        request.setOwner(project.getOwner());
        request.setCategory(project.getCategory());
        request.setStatus(project.getStatus());
        request.setStartDate(project.getStartDate());
        request.setDueDate(project.getDueDate());
        request.setHeadline(project.getHeadline());
        request.setDescription(project.getDescription());
        request.setProgress(project.getProgress());
        request.setPriority(project.getPriority());
        request.setClient(project.getClient());
        request.setBudget(project.getBudget());
        request.setHeroImage(project.getHeroImage());
        request.setIcon(project.getIcon());
        request.setAccentColor(project.getAccentColor());
        request.setTags(new ArrayList<>(project.getTags()));
        return request;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getProgress() {
        return progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public String getHeroImage() {
        return heroImage;
    }

    public void setHeroImage(String heroImage) {
        this.heroImage = heroImage;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getAccentColor() {
        return accentColor;
    }

    public void setAccentColor(String accentColor) {
        this.accentColor = accentColor;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags != null ? tags : new ArrayList<>();
    }
}
