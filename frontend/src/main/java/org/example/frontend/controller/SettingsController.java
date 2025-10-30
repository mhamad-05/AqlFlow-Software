package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import java.util.Map;

public class SettingsController implements SectionController {

    @FXML
    private StackPane miniSectionContainer;

    private HeaderController headerController;

    // Map each tab to its corresponding view
    private final Map<String, String> miniSections = Map.of(
            "Section1", "/org/example/frontend/views/settings/settings-section1-view.fxml",
            "Section2", "/org/example/frontend/views/settings/settings-section2-view.fxml",
            "Section3", "/org/example/frontend/views/settings/settings-section3-view.fxml",
            "Section4", "/org/example/frontend/views/settings/settings-section4-view.fxml"

    );

    @Override
    public void handleMiniTabClick(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("⚠️ Unknown tab clicked: " + tabName);
        }
    }


    @Override
    public void injectHeader(HeaderController headerController) {
        this.headerController = headerController;

        // Pass the header title, tabs, and callback
        headerController.createHeader(
                "Settings",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );

        // Load first section automatically
        switchMiniSection("Section1");
    }

    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        }
    }

}
