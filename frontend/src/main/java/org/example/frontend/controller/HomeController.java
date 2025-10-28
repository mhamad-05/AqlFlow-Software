package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import org.example.frontend.theme.ThemeManager;

public class HomeController {

    @FXML
    private Button themeToggleButton ;

    @FXML
    private void handleThemeToggle() {
        if (themeToggleButton.getScene() != null) {
            ThemeManager.toggleTheme(themeToggleButton.getScene());
            syncThemeToggleIcon();
        }
    }

    private void syncThemeToggleIcon() {
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "☀️" : "🌙");
        themeToggleButton.setAccessibleText(ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }
}
