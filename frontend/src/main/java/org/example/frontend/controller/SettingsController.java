// Manages the settings section and its subviews.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import java.util.Map;

// Loads configuration subpages using the shared header tabs.
public class SettingsController implements SectionController {

    @FXML
    private StackPane miniSectionContainer;

    private HeaderController headerController;

    // Maps each settings tab to its FXML resource.
    private final Map<String, String> miniSections = Map.of(
            "Section1", "/org/example/frontend/views/settings/settings-section1-view.fxml",
            "Section2", "/org/example/frontend/views/settings/settings-section2-view.fxml",
            "Section3", "/org/example/frontend/views/settings/settings-section3-view.fxml",
            "Section4", "/org/example/frontend/views/settings/settings-section4-view.fxml"

    );

    @Override
    // Loads the requested settings mini section on tab click.
    public void handleMiniTabClick(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("Unknown tab clicked: " + tabName);
        }
    }


    @Override
    // Creates the header and selects the default settings tab.
    public void injectHeader(HeaderController headerController) {
        this.headerController = headerController;

        headerController.createHeader(
                "Settings",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );

        switchMiniSection("Section1");
    }

    // Switches to the mini section associated with the provided key.
    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        }
    }

}
