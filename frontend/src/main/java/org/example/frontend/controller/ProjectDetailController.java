// Provides an editable detail view for a single project.
package org.example.frontend.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.frontend.client.ProjectsClient;
import org.example.frontend.model.Project;
import org.example.frontend.requests.ProjectRequest;

import java.nio.file.Files;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

// Handles displaying and editing project information.
public class ProjectDetailController {

    @FXML
    private StackPane heroBanner;
    @FXML
    private ImageView heroImage;
    @FXML
    private TextField nameField;
    @FXML
    private TextField projectCodeField;
    @FXML
    private TextField ownerField;
    @FXML
    private ComboBox<String> statusField;
    @FXML
    private TextField categoryField;
    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker dueDatePicker;
    @FXML
    private TextField clientField;
    @FXML
    private TextField budgetField;
    @FXML
    private Spinner<Integer> prioritySpinner;
    @FXML
    private Spinner<Integer> progressSpinner;
    @FXML
    private TextField accentColorField;
    @FXML
    private TextField iconField;
    @FXML
    private TextField heroImageField;
    @FXML
    private TextField headlineField;
    @FXML
    private TextArea descriptionArea;
    @FXML
    private FlowPane tagContainer;
    @FXML
    private TextField tagsField;
    @FXML
    private Button pdfButton;
    @FXML
    private Button editButton;
    @FXML
    private Button saveButton;
    @FXML
    private Button cancelButton;
    @FXML
    private Button closeButton;
    @FXML
    private javafx.scene.control.Label projectIcon;
    @FXML
    private javafx.scene.control.Label projectTitle;
    @FXML
    private javafx.scene.control.Label projectStatus;

    private Project project;
    private Consumer<Project> onProjectUpdated;
    private Runnable onProjectDeleted;
    private boolean editing;

    @FXML
    private void initialize() {
        statusField.getItems().addAll("PLANNING", "IN_PROGRESS", "COMPLETED", "ON_HOLD", "CANCELLED");
        prioritySpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 5, 1));
        progressSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
        nameField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (editing) {
                projectTitle.setText(newValue);
            }
        });
        accentColorField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (editing) {
                heroBanner.setStyle(String.format("-project-accent: %s;", newValue));
            }
        });
        iconField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (editing) {
                projectIcon.setText(newValue);
            }
        });
        setEditing(false);
    }

    // Applies the supplied project values to the form.
    public void setProject(Project project) {
        this.project = project;
        if (project == null) {
            return;
        }
        nameField.setText(project.getName());
        projectCodeField.setText(project.getProjectCode());
        ownerField.setText(project.getOwner());
        statusField.getSelectionModel().select(project.getStatus() != null ? project.getStatus().toUpperCase(Locale.ENGLISH) : "IN_PROGRESS");
        categoryField.setText(project.getCategory());
        startDatePicker.setValue(project.getStartDate());
        dueDatePicker.setValue(project.getDueDate());
        clientField.setText(project.getClient());
        budgetField.setText(project.getBudget() != null ? project.getBudget().toPlainString() : "");
        prioritySpinner.getValueFactory().setValue(project.getPriority() != null ? project.getPriority() : 1);
        progressSpinner.getValueFactory().setValue(project.getProgress());
        accentColorField.setText(project.getAccentColor());
        iconField.setText(project.getIcon());
        heroImageField.setText(project.getHeroImage());
        headlineField.setText(project.getHeadline());
        descriptionArea.setText(project.getDescription());
        updateTagsDisplay(project.getTags());
        projectIcon.setText(project.getIcon() != null ? project.getIcon() : "•");
        projectTitle.setText(project.getName());
        projectStatus.setText(project.getStatusDisplay());
        heroBanner.setStyle(String.format("-project-accent: %s;", project.getAccentColorOrDefault()));
        loadHeroImage(project.getHeroImage());
        setEditing(false);
    }

    // Registers a callback invoked when the project is saved.
    public void setOnProjectUpdated(Consumer<Project> onProjectUpdated) {
        this.onProjectUpdated = onProjectUpdated;
    }

    // Registers a callback invoked after the project is deleted.
    public void setOnProjectDeleted(Runnable onProjectDeleted) {
        this.onProjectDeleted = onProjectDeleted;
    }

    @FXML
    private void handleGeneratePdf() {
        if (project == null) {
            return;
        }
        try {
            byte[] pdf = ProjectsClient.downloadProjectPdf(project.getId());
            FileChooser chooser = new FileChooser();
            chooser.setInitialFileName(project.getProjectCode() + "-brief.pdf");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF", "*.pdf"));
            Stage stage = (Stage) pdfButton.getScene().getWindow();
            var file = chooser.showSaveDialog(stage);
            if (file != null) {
                Files.write(file.toPath(), pdf);
                showAlert(Alert.AlertType.INFORMATION, "Project brief exported", "The PDF was successfully generated.");
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Unable to export PDF", e.getMessage());
        }
    }

    @FXML
    private void handleEditProject() {
        setEditing(true);
    }

    @FXML
    private void handleSaveProject() {
        if (project == null) {
            return;
        }
        try {
            ProjectRequest payload = buildRequestFromFields();
            Project updated = ProjectsClient.updateProject(project.getId(), payload);
            setProject(updated);
            if (onProjectUpdated != null) {
                onProjectUpdated.accept(updated);
            }
            showAlert(Alert.AlertType.INFORMATION, "Project updated", "Changes saved successfully.");
        } catch (Exception ex) {
            showAlert(Alert.AlertType.ERROR, "Unable to save project", ex.getMessage());
        }
    }

    @FXML
    private void handleCancelEdit() {
        setProject(project);
    }

    @FXML
    private void handleDeleteProject() {
        if (project == null) {
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Delete project?");
        alert.setContentText("This action cannot be undone.");
        alert.showAndWait().ifPresent(button -> {
            if (button == javafx.scene.control.ButtonType.OK) {
                try {
                    ProjectsClient.deleteProject(project.getId());
                    if (onProjectDeleted != null) {
                        onProjectDeleted.run();
                    }
                    Stage stage = (Stage) closeButton.getScene().getWindow();
                    stage.close();
                } catch (Exception e) {
                    showAlert(Alert.AlertType.ERROR, "Unable to delete project", e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

    private void setEditing(boolean editing) {
        this.editing = editing;
        List.of(nameField, projectCodeField, ownerField, categoryField, clientField, budgetField,
                accentColorField, iconField, heroImageField, headlineField).forEach(field -> field.setEditable(editing));
        descriptionArea.setEditable(editing);
        statusField.setDisable(!editing);
        startDatePicker.setDisable(!editing);
        dueDatePicker.setDisable(!editing);
        prioritySpinner.setDisable(!editing);
        progressSpinner.setDisable(!editing);
        tagsField.setVisible(editing);
        tagsField.setManaged(editing);
        tagContainer.setVisible(!editing);
        tagContainer.setManaged(!editing);
        saveButton.setVisible(editing);
        saveButton.setManaged(editing);
        cancelButton.setVisible(editing);
        cancelButton.setManaged(editing);
        editButton.setDisable(editing);
        pdfButton.setDisable(editing);
        if (editing && project != null) {
            tagsField.setText(String.join(", ", project.getTags()));
        }
    }

    private void updateTagsDisplay(List<String> tags) {
        tagContainer.getChildren().clear();
        if (tags == null) {
            return;
        }
        for (String tag : tags) {
            javafx.scene.control.Label chip = new javafx.scene.control.Label(tag);
            chip.getStyleClass().add("detail-tag");
            tagContainer.getChildren().add(chip);
        }
    }

    private void loadHeroImage(String heroImagePath) {
        if (heroImagePath == null || heroImagePath.isBlank()) {
            heroImage.setImage(null);
            return;
        }
        var stream = getClass().getResourceAsStream(heroImagePath);
        if (stream != null) {
            heroImage.setImage(new Image(stream));
        } else {
            heroImage.setImage(null);
        }
    }

    private ProjectRequest buildRequestFromFields() {
        ProjectRequest payload = ProjectRequest.from(project);
        payload.setName(nameField.getText().trim());
        payload.setProjectCode(projectCodeField.getText().trim());
        payload.setOwner(ownerField.getText().trim());
        payload.setStatus(statusField.getValue());
        payload.setCategory(categoryField.getText().trim());
        payload.setStartDate(startDatePicker.getValue());
        payload.setDueDate(dueDatePicker.getValue());
        payload.setClient(clientField.getText().trim());
        payload.setHeadline(headlineField.getText().trim());
        payload.setDescription(descriptionArea.getText().trim());
        payload.setAccentColor(accentColorField.getText().trim());
        payload.setIcon(iconField.getText().trim());
        payload.setHeroImage(heroImageField.getText().trim());
        payload.setProgress(progressSpinner.getValue());
        payload.setPriority(prioritySpinner.getValue());
        payload.setTags(parseTags(tagsField.getText()));
        payload.setBudget(parseBudget(budgetField.getText()));
        return payload;
    }

    private List<String> parseTags(String tagsText) {
        if (tagsText == null || tagsText.isBlank()) {
            return List.of();
        }
        return List.of(tagsText.split(","))
                .stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    private java.math.BigDecimal parseBudget(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return new java.math.BigDecimal(text.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Budget must be a valid number");
        }
    }

    private void showAlert(Alert.AlertType type, String header, String content) {
        Platform.runLater(() -> {
            Alert alert = new Alert(type);
            alert.setHeaderText(header);
            alert.setContentText(content);
            alert.show();
        });
    }
}
