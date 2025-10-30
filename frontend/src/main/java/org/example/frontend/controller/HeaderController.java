package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import java.util.function.Consumer;

public class HeaderController {

    @FXML
    private Label headerLabel;

    @FXML
    private HBox miniTabsContainer;

    public HBox getMiniTabsContainer() {
        return miniTabsContainer;
    }

    /**
     * Creates the header title and dynamic tab buttons.
     *
     * @param title Header title (e.g., "Data Management")
     * @param sectionNames Tab labels (e.g., ["Section1", "Section2"])
     * @param onTabClicked Callback when a tab is clicked
     */
    public void createHeader(String title, String[] sectionNames, Consumer<String> onTabClicked) {
        headerLabel.setText(title);
        miniTabsContainer.getChildren().clear();

        for (String name : sectionNames) {
            Button tabButton = new Button(name);
            tabButton.getStyleClass().add("mini-tab-button");

            // Handle clicks: notify controller + style active tab
            tabButton.setOnAction(event -> {
                System.out.println("Clicked tab: " + name);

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
