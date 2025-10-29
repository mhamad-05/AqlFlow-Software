package org.example.frontend.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.frontend.theme.ThemeManager;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class HomeController {

    @FXML
    private Button themeToggleButton;

    @FXML
    private Button dashboardNavButton;

    @FXML
    private Button projectsNavButton;

    @FXML
    private Button hrNavButton;

    @FXML
    private Button financeNavButton;

    @FXML
    private Button settingsNavButton;

    @FXML
    private Label miniHeaderTitle;

    @FXML
    private HBox miniTabsContainer;

    @FXML
    private StackPane sectionContainer;

    private final ToggleGroup miniTabToggleGroup = new ToggleGroup();
    private final Map<Section, List<MiniTabDefinition>> sectionTabs = new EnumMap<>(Section.class);
    private final Map<Button, Section> sidebarMapping = new LinkedHashMap<>();
    private Button activeSidebarButton;

    @FXML
    private void initialize() {
        configureSections();
        configureSidebar();
        configureMiniTabBehavior();
        Platform.runLater(() -> {
            syncThemeToggleIcon();
            if (themeToggleButton.getScene() != null) {
                ThemeManager.applyTheme(themeToggleButton.getScene());
            }
        });
        selectSection(Section.DASHBOARD);
    }

    @FXML
    private void handleThemeToggle() {
        if (themeToggleButton.getScene() != null) {
            ThemeManager.toggleTheme(themeToggleButton.getScene());
            syncThemeToggleIcon();
        }
    }

    private void configureSections() {
        sectionTabs.put(Section.DASHBOARD, List.of(
                placeholderTab("Overview", "Live workflow health", "Monitor automation uptime and flow performance in real time."),
                placeholderTab("KPIs", "Key metrics", "Track throughput, accuracy, and savings to spot trends instantly."),
                placeholderTab("Reports", "Reporting center", "Build scheduled summaries for leadership and stakeholders.")));

        sectionTabs.put(Section.PROJECTS, List.of(
                placeholderTab("Active", "Active projects", "Review milestones, owners, and delivery confidence across current work."),
                placeholderTab("Archived", "Archived library", "Reference completed automations, lessons learned, and documentation."),
                placeholderTab("Teams", "Delivery teams", "See who is staffed, bandwidth signals, and collaboration channels.")));

        sectionTabs.put(Section.HR, List.of(
                placeholderTab("People", "Team directory", "Surface key people data, roles, and automation ownership."),
                placeholderTab("Recruiting", "Recruiting pipeline", "Track candidates, interviews, and hiring velocity."),
                placeholderTab("Policies", "People policies", "Store and manage policy updates, acknowledgements, and resources.")));

        sectionTabs.put(Section.FINANCE, List.of(
                placeholderTab("Budget", "Budget planning", "Compare planned spend versus actual automation ROI."),
                placeholderTab("Expenses", "Expense tracking", "Flag anomalies and approvals tied to automation costs."),
                placeholderTab("Forecasts", "Forecast outlook", "Model scenarios and projected savings for upcoming quarters.")));

        sectionTabs.put(Section.SETTINGS, List.of(
                placeholderTab("Profile", "Workspace profile", "Manage organization branding, domains, and security."),
                placeholderTab("Preferences", "Preferences", "Tune notifications, themes, and collaboration defaults."),
                placeholderTab("Integrations", "Integration hub", "Connect data sources and automation partners securely.")));
    }

    private void configureSidebar() {
        sidebarMapping.put(dashboardNavButton, Section.DASHBOARD);
        sidebarMapping.put(projectsNavButton, Section.PROJECTS);
        sidebarMapping.put(hrNavButton, Section.HR);
        sidebarMapping.put(financeNavButton, Section.FINANCE);
        sidebarMapping.put(settingsNavButton, Section.SETTINGS);

        sidebarMapping.forEach((button, section) -> {
            if (button != null) {
                button.setOnAction(event -> selectSection(section));
                button.setAccessibleText(section.getDisplayName() + " section");
            }
        });
    }

    private void configureMiniTabBehavior() {
        miniTabToggleGroup.selectedToggleProperty().addListener((observable, oldToggle, newToggle) -> {
            if (newToggle == null) {
                sectionContainer.getChildren().clear();
                return;
            }

            Object data = newToggle.getUserData();
            if (data instanceof MiniTabDefinition tabDefinition) {
                Node content = tabDefinition.contentSupplier().get();
                sectionContainer.getChildren().setAll(content);
                StackPane.setAlignment(content, Pos.TOP_LEFT);
            }
        });
    }

    private void selectSection(Section section) {
        if (section == null) {
            return;
        }

        updateActiveSidebarButton(findButtonForSection(section));
        miniHeaderTitle.setText(section.getDisplayName() + " Overview");
        populateMiniTabs(sectionTabs.getOrDefault(section, List.of()));
        selectFirstMiniTab();
    }

    private void populateMiniTabs(List<MiniTabDefinition> tabs) {
        miniTabsContainer.getChildren().clear();
        miniTabToggleGroup.getToggles().clear();

        for (MiniTabDefinition tab : tabs) {
            ToggleButton tabButton = new ToggleButton(tab.title());
            tabButton.getStyleClass().add("mini-tab-button");
            tabButton.setToggleGroup(miniTabToggleGroup);
            tabButton.setUserData(tab);
            tabButton.setFocusTraversable(false);
            tabButton.setAccessibleText("Open " + tab.title() + " tab");
            miniTabsContainer.getChildren().add(tabButton);
        }
    }

    private void selectFirstMiniTab() {
        List<Toggle> toggles = new ArrayList<>(miniTabToggleGroup.getToggles());
        if (!toggles.isEmpty()) {
            toggles.get(0).setSelected(true);
        } else {
            sectionContainer.getChildren().clear();
        }
    }

    private void updateActiveSidebarButton(Button targetButton) {
        if (activeSidebarButton != null) {
            activeSidebarButton.getStyleClass().remove("active");
        }
        activeSidebarButton = targetButton;
        if (activeSidebarButton != null && !activeSidebarButton.getStyleClass().contains("active")) {
            activeSidebarButton.getStyleClass().add("active");
        }
    }

    private Button findButtonForSection(Section section) {
        for (Map.Entry<Button, Section> entry : sidebarMapping.entrySet()) {
            if (entry.getValue() == section) {
                return entry.getKey();
            }
        }
        return null;
    }

    private MiniTabDefinition placeholderTab(String title, String heading, String description) {
        return new MiniTabDefinition(title, () -> buildPlaceholderContent(heading, description));
    }

    private Node buildPlaceholderContent(String heading, String description) {
        VBox container = new VBox(10);
        container.setAlignment(Pos.TOP_LEFT);
        container.getStyleClass().add("section-placeholder");

        Label headingLabel = new Label(heading);
        headingLabel.getStyleClass().add("section-placeholder-title");

        Label descriptionLabel = new Label(description);
        descriptionLabel.setWrapText(true);
        descriptionLabel.getStyleClass().add("section-placeholder-description");

        container.getChildren().addAll(headingLabel, descriptionLabel);
        return container;
    }

    private void syncThemeToggleIcon() {
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "☀️" : "🌙");
        themeToggleButton.setAccessibleText(ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }

    private enum Section {
        DASHBOARD("Dashboard"),
        PROJECTS("Projects"),
        HR("HR"),
        FINANCE("Finance"),
        SETTINGS("Settings");

        private final String displayName;

        Section(String displayName) {
            this.displayName = displayName;
        }

        String getDisplayName() {
            return displayName;
        }
    }

    private record MiniTabDefinition(String title, Supplier<Node> contentSupplier) {
    }
}
