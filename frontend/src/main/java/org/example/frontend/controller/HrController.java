// Manages the human resources section and its subviews.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import java.util.Map;

// Loads HR mini sections based on the selected tab.
public class HrController implements SectionController {

    @FXML
    private StackPane miniSectionContainer;

    private HeaderController headerController;

    // Maps tab names to their FXML resources.
    private final Map<String, String> miniSections = Map.of(
            "Section1", "/org/example/frontend/views/hr/hr-section1-view.fxml",
            "Section2", "/org/example/frontend/views/hr/hr-section2-view.fxml",
            "Section3", "/org/example/frontend/views/hr/hr-section3-view.fxml"
    );

    @Override
    // Loads the mini section associated with the clicked tab.
    public void handleMiniTabClick(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("Unknown tab clicked: " + tabName);
        }
    }


    @Override
    // Sets up the header and initial HR mini section.
    public void injectHeader(HeaderController headerController) {
        this.headerController = headerController;

        headerController.createHeader(
                "Hr",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );

        switchMiniSection("Section1");
    }

    // Switches the mini section content when triggered programmatically.
    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        }
    }

}
