package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.frontend.model.Project;

public class ProjectDetailController {

    @FXML
    private StackPane heroBanner;

    @FXML
    private ImageView heroImage;

    @FXML
    private Label projectIcon;

    @FXML
    private Label projectTitle;

    @FXML
    private Label projectStatus;

    @FXML
    private Label projectOwner;

    @FXML
    private Label projectDueDate;

    @FXML
    private Label projectCategory;

    @FXML
    private Label projectId;

    @FXML
    private Label projectDescription;

    @FXML
    private FlowPane tagContainer;

    @FXML
    private Button closeButton;

    private Project project;

    public void setProject(Project project) {
        this.project = project;
        projectIcon.setText(project.getIconGlyph());
        projectTitle.setText(project.getTitle());
        projectStatus.setText(project.getStatus());
        projectOwner.setText(project.getOwner());
        projectDueDate.setText(project.getDueDate());
        projectCategory.setText(project.getCategory());
        projectId.setText(project.getId());
        projectDescription.setText(project.getDescription());

        heroBanner.setStyle(String.format("-project-accent: %s;", project.getAccentColor()));
        tagContainer.getChildren().clear();
        project.getTags().forEach(tag -> {
            Label chip = new Label(tag);
            chip.getStyleClass().add("detail-tag");
            tagContainer.getChildren().add(chip);
        });

        if (project.getHeroImagePath() != null) {
            var stream = getClass().getResourceAsStream(project.getHeroImagePath());
            if (stream != null) {
                Image image = new Image(stream);
                heroImage.setImage(image);
            }
        }
    }

    @FXML
    private void handleGeneratePdf() {
        System.out.printf("Generate PDF for project %s%n", project != null ? project.getTitle() : "");
    }

    @FXML
    private void handleEditProject() {
        System.out.printf("Edit project %s%n", project != null ? project.getTitle() : "");
    }

    @FXML
    private void handleDeleteProject() {
        System.out.printf("Delete project %s%n", project != null ? project.getTitle() : "");
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
