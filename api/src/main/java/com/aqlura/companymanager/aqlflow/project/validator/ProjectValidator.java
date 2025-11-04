// Performs additional business validations on project requests.
package com.aqlura.companymanager.aqlflow.project.validator;

import com.aqlura.companymanager.aqlflow.project.dto.ProjectRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
// Applies domain-specific validation rules.
public class ProjectValidator {

    // Ensures date, color, icon, and tag fields meet business expectations.
    public void validate(ProjectRequest request) {
        if (request.getStartDate() != null && request.getDueDate() != null) {
            if (request.getDueDate().isBefore(request.getStartDate())) {
                throw new IllegalArgumentException("Due date cannot be before start date");
            }
        }
        if (request.getAccentColor() != null && !request.getAccentColor().isBlank()) {
            String color = request.getAccentColor();
            if (!(color.startsWith("#") && (color.length() == 7 || color.length() == 4))) {
                throw new IllegalArgumentException("Accent color must be a valid hex code");
            }
        }
        if (request.getIcon() != null && request.getIcon().length() > 16) {
            throw new IllegalArgumentException("Icon glyph must be 16 characters or less");
        }
        if (request.getTags() != null) {
            boolean hasEmptyTag = request.getTags().stream().anyMatch(tag -> !StringUtils.hasText(tag));
            if (hasEmptyTag) {
                throw new IllegalArgumentException("Tags cannot contain empty values");
            }
        }
    }
}
