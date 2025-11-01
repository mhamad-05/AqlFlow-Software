package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.frontend.model.Project;

import java.util.function.Consumer;

public class ProjectCardController {

    @FXML
    private StackPane cardRoot;

    @FXML
    private Label projectIcon;

    @FXML
    private Label projectTitle;

    @FXML
    private Label projectStatus;

    @FXML
    private Label projectSubtitle;

    @FXML
    private Label projectOwner;

    @FXML
    private Label projectDueDate;

    @FXML
    private Label projectCategory;

    @FXML
    private ProgressBar projectProgress;

    @FXML
    private Label projectProgressLabel;

    @FXML
    private FlowPane tagContainer;

    @FXML
    private VBox progressWrapper;

    private Project project;
    private Consumer<Project> onOpenDetail;

    public void setProject(Project project) {
        this.project = project;
        projectIcon.setText(project.getIconGlyph());
        projectTitle.setText(project.getTitle());
        projectStatus.setText(project.getStatus());
        String subtitle = formatSubtitle(project.getDescription());
        projectSubtitle.setText(subtitle);
        boolean showSubtitle = !subtitle.isEmpty();
        projectSubtitle.setVisible(showSubtitle);
        projectSubtitle.setManaged(showSubtitle);
        projectOwner.setText(project.getOwner());
        projectDueDate.setText(project.getDueDate());
        projectCategory.setText(project.getCategory());
        double progressValue = Math.max(0, Math.min(100, project.getCompletion())) / 100.0;
        projectProgress.setProgress(progressValue);
        projectProgressLabel.setText(String.format("%d%%", project.getCompletion()));
        boolean showProgress = project.getCompletion() > 0;
        progressWrapper.setVisible(showProgress);
        progressWrapper.setManaged(showProgress);

        cardRoot.setStyle(String.format("-project-accent: %s;", project.getAccentColor()));

        tagContainer.getChildren().clear();
        project.getTags().forEach(tag -> {
            Label badge = new Label(tag);
            badge.getStyleClass().add("project-tag");
            tagContainer.getChildren().add(badge);
        });
    }

    private String formatSubtitle(String description) {
        if (description == null || description.isBlank()) {
            return "";
        }
        String trimmed = description.trim();
        if (trimmed.length() <= 72) {
            return trimmed;
        }
        return trimmed.substring(0, 69).trim() + "…";
    }

    public void setOnOpenDetail(Consumer<Project> onOpenDetail) {
        this.onOpenDetail = onOpenDetail;
    }

    @FXML
    private void handleOpenDetail() {
        if (onOpenDetail != null && project != null) {
            onOpenDetail.accept(project);
        }
    }
}
