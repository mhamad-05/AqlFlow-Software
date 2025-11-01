package org.example.frontend.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.example.frontend.model.Project;
import org.example.frontend.theme.ThemeManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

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
    private Label totalProjectsValue;

    @FXML
    private Label activeProjectsValue;

    @FXML
    private Label completedProjectsValue;

    @FXML
    private Label upcomingMilestonesValue;

    private final ObservableList<Project> projects = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        configureFilters();
        seedProjects();
        renderProjects(projects);
        updateSummary(projects);

        searchField.textProperty().addListener((obs, oldValue, newValue) -> applyFilters());
        statusFilter.valueProperty().addListener((obs, oldValue, newValue) -> applyFilters());
        sortFilter.valueProperty().addListener((obs, oldValue, newValue) -> applyFilters());
    }

    private void configureFilters() {
        statusFilter.setItems(FXCollections.observableArrayList("All", "In Progress", "Planning", "Completed", "On Hold"));
        statusFilter.getSelectionModel().selectFirst();

        sortFilter.setItems(FXCollections.observableArrayList("Due Date", "Progress", "Title"));
        sortFilter.getSelectionModel().selectFirst();
    }

    private void seedProjects() {
        projects.setAll(
                new Project(
                        "PRJ-001",
                        "AI Chatbot Platform",
                        "Amelia Reed",
                        "In Progress",
                        "Oct 12, 2024",
                        68,
                        "Automation",
                        "Unified conversational AI platform connecting support, marketing, and sales workflows.",
                        List.of("AI", "Customer Success", "Automation"),
                        "/org/example/frontend/images/imageSlide1.png",
                        "🤖",
                        "#6366F1"
                ),
                new Project(
                        "PRJ-002",
                        "Revenue Intelligence Dashboard",
                        "Marcus Lee",
                        "Planning",
                        "Dec 3, 2024",
                        32,
                        "Analytics",
                        "Interactive analytics workspace integrating finance KPIs with predictive forecasting.",
                        List.of("Finance", "Analytics", "Dashboard"),
                        "/org/example/frontend/images/imageSlide2.png",
                        "📊",
                        "#0EA5E9"
                ),
                new Project(
                        "PRJ-003",
                        "PeopleOps Automation Suite",
                        "Sara Collins",
                        "Completed",
                        "Aug 21, 2024",
                        100,
                        "HR",
                        "Automated onboarding, learning, and compliance flows tailored to distributed teams.",
                        List.of("HR", "Automation", "Compliance"),
                        "/org/example/frontend/images/imageSlide3.png",
                        "🧩",
                        "#10B981"
                ),
                new Project(
                        "PRJ-004",
                        "Procurement Modernization",
                        "David Nwosu",
                        "In Progress",
                        "Nov 8, 2024",
                        54,
                        "Operations",
                        "Digitized vendor evaluation, contract workflows, and AI-assisted spend controls.",
                        List.of("Operations", "Vendors", "AI"),
                        "/org/example/frontend/images/imageSlide2.png",
                        "🛠",
                        "#F59E0B"
                ),
                new Project(
                        "PRJ-005",
                        "Sustainability Insights Hub",
                        "Talia Gomez",
                        "On Hold",
                        "Jan 15, 2025",
                        18,
                        "ESG",
                        "Consolidated ESG reporting hub with automated carbon intelligence and supplier scoring.",
                        List.of("ESG", "Sustainability", "Reporting"),
                        "/org/example/frontend/images/imageSlide1.png",
                        "🌿",
                        "#22D3EE"
                )
        );
    }

    private void applyFilters() {
        String query = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase(Locale.ENGLISH);
        String statusSelection = statusFilter.getValue();
        String sortSelection = sortFilter.getValue();

        List<Project> filtered = projects.stream()
                .filter(project -> query.isEmpty() || project.getTitle().toLowerCase(Locale.ENGLISH).contains(query)
                        || project.getOwner().toLowerCase(Locale.ENGLISH).contains(query)
                        || project.getCategory().toLowerCase(Locale.ENGLISH).contains(query))
                .filter(project -> "All".equals(statusSelection) || project.getStatus().equalsIgnoreCase(statusSelection))
                .collect(Collectors.toCollection(ArrayList::new));

        Comparator<Project> comparator = switch (sortSelection) {
            case "Progress" -> Comparator.comparingInt(Project::getCompletion).reversed();
            case "Title" -> Comparator.comparing(Project::getTitle, String.CASE_INSENSITIVE_ORDER);
            default -> Comparator.comparing(Project::getDueDate);
        };
        filtered.sort(comparator);

        renderProjects(filtered);
        updateSummary(filtered);
    }

    private void renderProjects(List<Project> items) {
        projectCardsPane.getChildren().clear();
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

    private void updateSummary(List<Project> filtered) {
        totalProjectsValue.setText(String.valueOf(filtered.size()));
        activeProjectsValue.setText(String.valueOf(filtered.stream().filter(p -> "In Progress".equalsIgnoreCase(p.getStatus())).count()));
        completedProjectsValue.setText(String.valueOf(filtered.stream().filter(p -> p.getCompletion() >= 100).count()));
        upcomingMilestonesValue.setText(String.valueOf(Math.max(1, filtered.size() / 2)));
    }

    private void openProjectDetail(Project project) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/frontend/views/projects/project-detail-view.fxml"));
            StackPane detailRoot = loader.load();
            ProjectDetailController detailController = loader.getController();
            detailController.setProject(project);

            Scene scene = new Scene(detailRoot);
            scene.getStylesheets().add(ThemeManager.getBaseStylesheet());
            scene.getStylesheets().add(getClass().getResource("/org/example/frontend/styles/project-detail-view-style.css").toExternalForm());
            ThemeManager.applyTheme(scene);
            scene.setFill(Color.TRANSPARENT);

            Stage stage = new Stage(StageStyle.TRANSPARENT);
            stage.initOwner(sectionRoot.getScene().getWindow());
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setTitle(project.getTitle());
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Unable to open project detail view", e);
        }
    }

    @FXML
    private void handleCreateProject() {
        System.out.println("Create Project action triggered (placeholder)");
    }
}
