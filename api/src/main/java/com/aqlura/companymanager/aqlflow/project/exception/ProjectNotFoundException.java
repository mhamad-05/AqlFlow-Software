// Signals that a requested project entity could not be located.
package com.aqlura.companymanager.aqlflow.project.exception;

public class ProjectNotFoundException extends RuntimeException {
    // Builds a message that identifies the missing project.
    public ProjectNotFoundException(Long id) {
        super("Project with id " + id + " was not found");
    }
}
