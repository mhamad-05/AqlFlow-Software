// Provides reusable specifications for filtering project records.
package com.aqlura.companymanager.aqlflow.project;

import org.springframework.data.jpa.domain.Specification;

// Utility holder for building query specifications.
public final class ProjectSpecifications {

    private ProjectSpecifications() {
    }

    // Filters projects by their current status when provided.
    public static Specification<Project> hasStatus(ProjectStatus status) {
        return (root, query, builder) -> status == null ? null : builder.equal(root.get("status"), status);
    }

    // Matches projects within a given category, ignoring case.
    public static Specification<Project> belongsToCategory(String category) {
        return (root, query, builder) -> category == null || category.isBlank() ? null
                : builder.equal(builder.lower(root.get("category")), category.toLowerCase());
    }

    // Limits results to those owned by the specified person.
    public static Specification<Project> ownedBy(String owner) {
        return (root, query, builder) -> owner == null || owner.isBlank() ? null
                : builder.equal(builder.lower(root.get("owner")), owner.toLowerCase());
    }

    // Builds a search specification covering key text fields.
    public static Specification<Project> search(String queryText) {
        if (queryText == null || queryText.isBlank()) {
            return null;
        }
        String likeValue = "%" + queryText.toLowerCase() + "%";
        return (root, query, builder) -> builder.or(
                builder.like(builder.lower(root.get("name")), likeValue),
                builder.like(builder.lower(root.get("owner")), likeValue),
                builder.like(builder.lower(root.get("category")), likeValue),
                builder.like(builder.lower(root.get("projectCode")), likeValue)
        );
    }
}
