// Handles creation and editing of projects within a modal form.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.frontend.client.ProjectsClient;
import org.example.frontend.model.Project;
import org.example.frontend.requests.ProjectRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

// Captures user input and submits project payloads to the API.
public class ProjectFormController {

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
    private TextField tagsField;
    @FXML
    private Button saveButton;
    @FXML
    private Button cancelButton;

    private Stage stage;
    private Consumer<Project> onProjectSaved;
    private Project existing;
    private boolean manualCodeEdit;

    @FXML
    private void initialize() {
        statusField.getItems().addAll("PLANNING", "IN_PROGRESS", "COMPLETED", "ON_HOLD", "CANCELLED");
        statusField.getSelectionModel().select("PLANNING");
        prioritySpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 5, 1));
        progressSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));

        projectCodeField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!oldValue.equals(newValue)) {
                manualCodeEdit = true;
            }
        });
        nameField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!manualCodeEdit && (projectCodeField.getText() == null || projectCodeField.getText().isBlank())) {
                projectCodeField.setText(generateCodeFromName(newValue));
            }
        });
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setOnProjectSaved(Consumer<Project> onProjectSaved) {
        this.onProjectSaved = onProjectSaved;
    }

    public void setProject(Project project) {
        this.existing = project;
        if (project == null) {
            return;
        }
        manualCodeEdit = true;
        nameField.setText(project.getName());
        projectCodeField.setText(project.getProjectCode());
        ownerField.setText(project.getOwner());
        statusField.getSelectionModel().select(project.getStatus() != null ? project.getStatus().toUpperCase(Locale.ENGLISH) : "PLANNING");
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
        tagsField.setText(String.join(", ", project.getTags()));
    }

    @FXML
    private void handleSave() {
        try {
            ProjectRequest payload = new ProjectRequest();
            payload.setId(existing != null ? existing.getId() : null);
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
            payload.setBudget(parseBudget(budgetField.getText()));
            payload.setTags(parseTags(tagsField.getText()));

            Project result = existing == null
                    ? ProjectsClient.createProject(payload)
                    : ProjectsClient.updateProject(existing.getId(), payload);

            if (onProjectSaved != null) {
                onProjectSaved.accept(result);
            }
            if (stage != null) {
                stage.close();
            }
        } catch (Exception ex) {
            showError("Unable to save project", ex.getMessage());
        }
    }

    @FXML
    private void handleCancel() {
        if (stage != null) {
            stage.close();
        }
    }

    private BigDecimal parseBudget(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return new BigDecimal(text.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Budget must be numeric");
        }
    }

    private List<String> parseTags(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return List.of(text.split(","))
                .stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    private String generateCodeFromName(String name) {
        if (name == null || name.isBlank()) {
            return "";
        }
        String base = name.replaceAll("[^A-Za-z0-9]", "").toUpperCase(Locale.ENGLISH);
        if (base.length() > 5) {
            base = base.substring(0, 5);
        }
        return base + "-" + System.currentTimeMillis() % 1000;
    }

    private void showError(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.show();
    }
}
