// Manages the top-level projects section tabs.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

import java.util.LinkedHashMap;
import java.util.Map;

// Loads project-specific subviews when tabs are selected.
public class ProjectsController implements SectionController {

    @FXML
    private StackPane miniSectionContainer;

    private final Map<String, String> miniSections = new LinkedHashMap<>();

    public ProjectsController() {
        miniSections.put("Project Manager", "/org/example/frontend/views/projects/projects-section1-view.fxml");
        miniSections.put("Proposals", "/org/example/frontend/views/projects/projects-section2-view.fxml");
        miniSections.put("Portfolio", "/org/example/frontend/views/projects/projects-section3-view.fxml");
    }

    @Override
    // Handles clicks from the header mini tabs.
    public void handleMiniTabClick(String tabName) {
        switchMiniSection(tabName);
    }

    @Override
    // Creates the header and loads the default project subsection.
    public void injectHeader(HeaderController headerController) {
        headerController.createHeader(
                "Projects",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );
        switchMiniSection("Project Manager");
    }

    // Switches the mini section based on the provided tab name.
    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("Unknown tab clicked: " + tabName);
        }
    }
}
