package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

import java.util.LinkedHashMap;
import java.util.Map;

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
    public void handleMiniTabClick(String tabName) {
        switchMiniSection(tabName);
    }

    @Override
    public void injectHeader(HeaderController headerController) {
        headerController.createHeader(
                "Projects",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );
        switchMiniSection("Project Manager");
    }

    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("⚠️ Unknown tab clicked: " + tabName);
        }
    }
}
