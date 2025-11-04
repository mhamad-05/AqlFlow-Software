// Manages the nested views within the data management section.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import java.util.Map;

// Loads mini sections for the data management area.
public class DataManagementController implements SectionController {

    @FXML
    private StackPane miniSectionContainer;

    private HeaderController headerController;

    // Maps each tab key to its corresponding FXML resource.
    private final Map<String, String> miniSections = Map.of(
            "Section1", "/org/example/frontend/views/data-management/data-management-section1-view.fxml",
            "Section2", "/org/example/frontend/views/data-management/data-management-section2-view.fxml",
            "Section3", "/org/example/frontend/views/data-management/data-management-section3-view.fxml"
    );

    @Override
    // Loads the requested mini section when the header tab is clicked.
    public void handleMiniTabClick(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("Unknown tab clicked: " + tabName);
        }
    }


    @Override
    // Configures the header and loads the default mini section.
    public void injectHeader(HeaderController headerController) {
        this.headerController = headerController;

        headerController.createHeader(
                "Data Management",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );

        switchMiniSection("Section1");
    }

    // Switches the mini section content based on the provided tab name.
    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        }
    }

}
