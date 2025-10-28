package org.example.frontend.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;
import org.example.frontend.client.AuthClient;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private CheckBox rememberMeCheckBox;
    @FXML
    private Hyperlink forgotPasswordLink;
    @FXML
    private Button themeToggleButton;

    @FXML
    private void initialize() {
        Platform.runLater(this::syncThemeToggleIcon);
    }

    @FXML
    private void handleLogin() {
        boolean loggedIn = AuthClient.login(emailField.getText(), passwordField.getText());
        if(loggedIn) {
            try {
                SceneManager.switcher(Scenes.welcome());
            } catch (IOException e) {
                throw new RuntimeException("Unable to open register view", e);
            }
        }
    }

    @FXML
    private void handleForgotPassword() {
        forgotPasswordLink.setVisited(true);
        // Integration point for password recovery flow
    }

    @FXML
    private void handleSwitchToRegister() {
        try {
            SceneManager.switcher(Scenes.register());
        } catch (IOException e) {
            throw new RuntimeException("Unable to open register view", e);
        }
    }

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
