// Coordinates project listings, filters, and modal dialogs.
package org.example.frontend.controller;

import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import org.example.frontend.client.ProjectsClient;
import org.example.frontend.model.Project;
import org.example.frontend.model.ProjectSummary;
import org.example.frontend.theme.ThemeManager;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

// Fetches projects and renders cards along with summary metrics.
public class ProjectManagerController {

    @FXML
    private BorderPane sectionRoot;
    @FXML
    private TextField searchField;
    @FXML
    private ComboBox<String> statusFilter;
    @FXML
    private ComboBox<String> sortFilter;
    @FXML
    private FlowPane projectCardsPane;
    @FXML
    private StackPane projectCardsWrapper;
    @FXML
    private Label emptyPlaceholder;
    @FXML
    private Label totalProjectsValue;
    @FXML
    private Label activeProjectsValue;
    @FXML
    private Label completedProjectsValue;
    @FXML
    private Label upcomingMilestonesValue;

    private final ObservableList<Project> projects = FXCollections.observableArrayList();
    private final PauseTransition searchDebounce = new PauseTransition(Duration.millis(320));
    private Task<ProjectsPayload> currentTask;

    @FXML
    private void initialize() {
        configureProjectGrid();
        configureFilters();
        searchDebounce.setOnFinished(evt -> fetchProjects());
        fetchProjects();
    }

    // Ensures the card grid spans the available width.
    private void configureProjectGrid() {
        projectCardsPane.prefWidthProperty().bind(projectCardsWrapper.widthProperty());
        projectCardsPane.prefWrapLengthProperty().bind(projectCardsWrapper.widthProperty());
    }

    // Wires up search, status, and sort controls to reload projects.
    private void configureFilters() {
        statusFilter.setItems(FXCollections.observableArrayList("All", "In Progress", "Planning", "Completed", "On Hold", "Cancelled"));
        statusFilter.getSelectionModel().selectFirst();
        sortFilter.setItems(FXCollections.observableArrayList("Due Date", "Progress", "Title"));
        sortFilter.getSelectionModel().selectFirst();

        searchField.textProperty().addListener((obs, oldValue, newValue) -> {
            searchDebounce.playFromStart();
        });
        statusFilter.valueProperty().addListener((obs, oldValue, newValue) -> fetchProjects());
        sortFilter.valueProperty().addListener((obs, oldValue, newValue) -> fetchProjects());
    }

    // Loads projects from the API along with summary statistics.
    private void fetchProjects() {
        String search = searchField.getText();
        String status = resolveStatusFilter();
        String sort = resolveSortFilter();

        setLoading(true);
        Task<ProjectsPayload> task = new Task<>() {
            @Override
            protected ProjectsPayload call() {
                List<Project> data = ProjectsClient.fetchProjects(search, status, null, null, sort);
                ProjectSummary summary = ProjectsClient.fetchSummary(search, status, null, null);
                return new ProjectsPayload(data, summary);
            }
        };
        currentTask = task;
        task.setOnSucceeded(evt -> {
            if (currentTask != task) {
                return;
            }
            ProjectsPayload payload = task.getValue();
            projects.setAll(payload.projects());
            renderProjects(projects);
            applySummary(payload.summary());
            setLoading(false);
        });
        task.setOnFailed(evt -> {
            if (currentTask != task) {
                return;
            }
            setLoading(false);
            showError("Unable to load projects", task.getException());
        });
        Thread thread = new Thread(task, "projects-loader");
        thread.setDaemon(true);
        thread.start();
    }

    // Renders the set of project cards for the provided list.
    private void renderProjects(List<Project> items) {
        projectCardsPane.getChildren().clear();
        boolean hasProjects = items != null && !items.isEmpty();
        updateEmptyState(hasProjects);
        if (!hasProjects) {
            return;
        }
        for (Project project : items) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/frontend/views/projects/project-card.fxml"));
                Node cardNode = loader.load();
                ProjectCardController cardController = loader.getController();
                cardController.setProject(project);
                cardController.setOnOpenDetail(this::openProjectDetail);
                projectCardsPane.getChildren().add(cardNode);
            } catch (IOException e) {
                throw new RuntimeException("Unable to load project card", e);
            }
        }
    }

    // Updates the metric tiles with the latest summary information.
    private void applySummary(ProjectSummary summary) {
        if (summary == null) {
            totalProjectsValue.setText("0");
            activeProjectsValue.setText("0");
            completedProjectsValue.setText("0");
            upcomingMilestonesValue.setText("0");
            return;
        }
        totalProjectsValue.setText(String.valueOf(summary.getTotal()));
        activeProjectsValue.setText(String.valueOf(summary.getActive()));
        completedProjectsValue.setText(String.valueOf(summary.getCompleted()));
        upcomingMilestonesValue.setText(String.valueOf(summary.getUpcoming()));
    }

    // Opens the detailed project dialog for inspection or editing.
    private void openProjectDetail(Project project) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/frontend/views/projects/project-detail-view.fxml"));
            StackPane detailRoot = loader.load();
            ProjectDetailController detailController = loader.getController();
            detailController.setProject(project);

            detailController.setOnProjectUpdated(updated -> {
                fetchProjects();
            });
            detailController.setOnProjectDeleted(() -> fetchProjects());

            Scene scene = new Scene(detailRoot);
            scene.getStylesheets().add(ThemeManager.getBaseStylesheet());
            scene.getStylesheets().add(getClass().getResource("/org/example/frontend/styles/project-detail-view-style.css").toExternalForm());
            ThemeManager.applyTheme(scene);
            scene.setFill(Color.TRANSPARENT);

            Stage stage = new Stage(StageStyle.TRANSPARENT);
            stage.initOwner(sectionRoot.getScene().getWindow());
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setTitle(project.getName());
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Unable to open project detail view", e);
        }
    }

    @FXML
    // Opens the project form dialog for creating a new entry.
    private void handleCreateProject() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/frontend/views/projects/project-form-dialog.fxml"));
            StackPane dialogRoot = loader.load();
            ProjectFormController formController = loader.getController();
            Stage stage = new Stage(StageStyle.TRANSPARENT);
            formController.setStage(stage);
            formController.setOnProjectSaved(project -> fetchProjects());

            Scene scene = new Scene(dialogRoot);
            scene.getStylesheets().add(ThemeManager.getBaseStylesheet());
            scene.getStylesheets().add(getClass().getResource("/org/example/frontend/styles/project-detail-view-style.css").toExternalForm());
            ThemeManager.applyTheme(scene);
            scene.setFill(Color.TRANSPARENT);

            stage.initOwner(sectionRoot.getScene().getWindow());
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Unable to open project form", e);
        }
    }

    // Adjusts UI feedback while project data is loading.
    private void setLoading(boolean loading) {
        sectionRoot.setCursor(loading ? Cursor.WAIT : Cursor.DEFAULT);
        projectCardsPane.setDisable(loading);
        projectCardsPane.setOpacity(loading ? 0.5 : 1.0);
        emptyPlaceholder.setDisable(loading);
        emptyPlaceholder.setOpacity(loading ? 0.5 : 1.0);
    }

    // Converts the selected status filter into a backend-friendly value.
    private String resolveStatusFilter() {
        String selected = statusFilter.getValue();
        if (selected == null || "All".equalsIgnoreCase(selected)) {
            return null;
        }
        return selected.replace(" ", "_").toUpperCase(Locale.ENGLISH);
    }

    // Converts the chosen sort label into an API sort parameter.
    private String resolveSortFilter() {
        String selected = sortFilter.getValue();
        if (selected == null) {
            return null;
        }
        return switch (selected) {
            case "Progress" -> "progress";
            case "Title" -> "title";
            default -> "dueDate";
        };
    }

    // Displays an error alert when project fetching fails.
    private void showError(String message, Throwable throwable) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(message);
        alert.setContentText(throwable != null ? throwable.getMessage() : "Unexpected error");
        alert.show();
    }

    // Shows or hides the empty-state message based on project availability.
    private void updateEmptyState(boolean hasProjects) {
        emptyPlaceholder.setVisible(!hasProjects);
        emptyPlaceholder.setManaged(!hasProjects);
    }

    private record ProjectsPayload(List<Project> projects, ProjectSummary summary) {
    }
}
