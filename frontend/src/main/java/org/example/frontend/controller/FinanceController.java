package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

import java.util.LinkedHashMap;
import java.util.Map;

public class FinanceController implements SectionController {

    @FXML
    private StackPane miniSectionContainer;

    private final Map<String, String> miniSections = new LinkedHashMap<>();

    public FinanceController() {
        miniSections.put("Dashboard", "/org/example/frontend/views/finance/finance-section1-view.fxml");
        miniSections.put("Budget Management", "/org/example/frontend/views/finance/finance-section2-view.fxml");
        miniSections.put("Expense Tracking", "/org/example/frontend/views/finance/finance-section3-view.fxml");
        miniSections.put("Financial Reports", "/org/example/frontend/views/finance/finance-section4-view.fxml");
    }

    @Override
    public void handleMiniTabClick(String tabName) {
        switchMiniSection(tabName);
    }

    @Override
    public void injectHeader(HeaderController headerController) {
        headerController.createHeader(
                "Finance",
                miniSections.keySet().toArray(new String[0]),
                this::switchMiniSection
        );
        switchMiniSection("Dashboard");
    }

    private void switchMiniSection(String tabName) {
        String fxmlPath = miniSections.get(tabName);
        if (fxmlPath != null) {
            HomeController.switchMiniSection(miniSectionContainer, fxmlPath);
        } else {
            System.out.println("⚠ Unknown tab clicked: " + tabName);
        }
    }
}