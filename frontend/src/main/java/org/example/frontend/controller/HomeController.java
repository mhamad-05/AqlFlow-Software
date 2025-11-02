package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import org.example.frontend.client.AuthClient;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;
import org.example.frontend.util.SessionManager;

import java.io.IOException;

public class HomeController {

    @FXML
    private Button themeToggleButton;

    @FXML
    private StackPane mainSectionContainer;

    @FXML
    private HeaderController dynamicHeaderController;

    @FXML
    private Button logoutButton;

    // -------------------------------
    // 🔘 THEME TOGGLING
    // -------------------------------
    @FXML
    private void handleThemeToggle() {
        if (themeToggleButton.getScene() != null) {
            ThemeManager.toggleTheme(themeToggleButton.getScene());
            syncThemeToggleIcon();
        }
    }

    @FXML
    public void handleLogout() {
        try {
            String token = SessionManager.getAuthToken();
            if (token != null) {
                AuthClient.logout(token);
            }

            SessionManager.clearSession();

            SceneManager.switcher(Scenes.login());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void syncThemeToggleIcon() {
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "☀" : "🌙");
        themeToggleButton.setAccessibleText(
                ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }

    // -------------------------------
    // 🔘 MINI SECTION SWITCHER
    // -------------------------------
    public static void switchMiniSection(StackPane miniSectionContainer, String fxmlPath) {
        try {
            System.out.println("Switching to: " + fxmlPath);
            FXMLLoader loader = new FXMLLoader(HomeController.class.getResource(fxmlPath));
            Node sectionView = loader.load();
            applyFullSize(sectionView, miniSectionContainer);

            // Apply finance CSS if it's a finance section
            if (fxmlPath.contains("finance/") && sectionView instanceof Parent) {
                String financeCss = HomeController.class.getResource("/org/example/frontend/styles/finance-view-style.css").toExternalForm();
                ((Parent) sectionView).getStylesheets().add(financeCss);
            }

            miniSectionContainer.getChildren().setAll(sectionView);
            System.out.println("Loaded view: " + sectionView);
        } catch (IOException e) {
            e.printStackTrace();
            Label fallback = new Label("Error loading section: " + fxmlPath);
            applyFullSize(fallback, miniSectionContainer);
            miniSectionContainer.getChildren().setAll(fallback);
        }
    }

    // -------------------------------
    // 🔘 MAIN SECTION SWITCHER
    // -------------------------------
    private void switchSection(String fxmlPath, String title, String[] miniTabs) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent sectionContent = loader.load();

        Object controller = loader.getController();

        if (controller instanceof SectionController sectionController) {
            sectionController.injectHeader(dynamicHeaderController);
        } else {
            // Fallback — just create header without callbacks
            dynamicHeaderController.createHeader(title, miniTabs, tab -> {});
        }

        applyFullSize(sectionContent, mainSectionContainer);
        mainSectionContainer.getChildren().setAll(sectionContent);
    }

    // -------------------------------
    // 🔘 NAVIGATION BUTTON HANDLERS
    // -------------------------------
    @FXML
    public void switchToDataManagement() throws IOException {
        switchSection(
                "/org/example/frontend/views/data-management-view.fxml",
                "Data Management",
                new String[]{"Section1", "Section2", "Section3"}
        );
    }

    @FXML
    public void switchToProjects() throws IOException {
        switchSection(
                "/org/example/frontend/views/projects-view.fxml",
                "Projects",
                new String[]{"Section1", "Section2", "Section3"}
        );
    }

    @FXML
    public void switchToHR() throws IOException {
        switchSection(
                "/org/example/frontend/views/hr-view.fxml",
                "HR",
                new String[]{"Section1", "Section2", "Section3"}
        );
    }

    @FXML
    public void switchToFinance() throws IOException {
        switchSection(
                "/org/example/frontend/views/finance-view.fxml",
                "Finance",
                new String[]{"Dashboard", "Budget Management", "Expense Tracking", "Financial Reports"}
        );
    }

    @FXML
    public void switchToSettings() throws IOException {
        switchSection(
                "/org/example/frontend/views/settings-view.fxml",
                "Settings",
                new String[]{"Section1", "Section2", "Section3","Section4"}
        );
    }

    private static void applyFullSize(Node node, StackPane container) {
        if (node instanceof Region region) {
            region.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            if (!region.prefWidthProperty().isBound()) {
                region.prefWidthProperty().bind(container.widthProperty());
            }
            if (!region.prefHeightProperty().isBound()) {
                region.prefHeightProperty().bind(container.heightProperty());
            }
        }
    }
}