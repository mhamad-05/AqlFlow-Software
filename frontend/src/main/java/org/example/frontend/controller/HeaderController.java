// Controls the shared header and mini-tab navigation.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import java.util.function.Consumer;

// Builds header titles and tab buttons for section views.
public class HeaderController {

    @FXML
    private Label headerLabel;

    @FXML
    private HBox miniTabsContainer;

    public HBox getMiniTabsContainer() {
        return miniTabsContainer;
    }

    // Creates the header title and dynamic tab buttons.
    public void createHeader(String title, String[] sectionNames, Consumer<String> onTabClicked) {
        headerLabel.setText(title);
        miniTabsContainer.getChildren().clear();

        for (String name : sectionNames) {
            Button tabButton = new Button(name);
            tabButton.getStyleClass().add("mini-tab-button");

            // Handle clicks: notify controller and style the active tab.
            tabButton.setOnAction(event -> {
                onTabClicked.accept(name);

                miniTabsContainer.getChildren().forEach(
                        node -> node.getStyleClass().remove("active-tab")
                );
                tabButton.getStyleClass().add("active-tab");
            });

            miniTabsContainer.getChildren().add(tabButton);
        }
    }
}
