// Handles login form interactions and theme switching.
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
import org.example.frontend.util.SessionManager;
import org.example.frontend.client.AuthClient;
import org.example.frontend.model.UserModel;
import java.io.IOException;
import java.util.prefs.Preferences;

// Coordinates authentication input and session creation.
public class LoginController {
    private final Preferences prefs = Preferences.userNodeForPackage(LoginController.class);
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

    private static final String PREF_EMAIL_KEY = "rememberedEmail";
    private static final String PREF_PASS_KEY = "rememberedPassword";
    private static final String PREF_REMEMBER_KEY = "rememberMe";

    @FXML
    private void initialize() {
        Platform.runLater(this::syncThemeToggleIcon);
        boolean remember = prefs.getBoolean(PREF_REMEMBER_KEY, false);

        if (remember) {
            emailField.setText(prefs.get(PREF_EMAIL_KEY, ""));
            passwordField.setText(prefs.get(PREF_PASS_KEY, ""));
            rememberMeCheckBox.setSelected(true);
        }
    }

    @FXML
    private void handleLogin() throws IOException {
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        UserModel user = AuthClient.login(email, password);

        if (user != null && user.getToken() != null) {
            SessionManager.startSession(user);
            handleRememberMe(email, password);
            SceneManager.switcher(Scenes.home());
        } else {
            passwordField.clear();
            passwordField.setPromptText("Invalid credentials");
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
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "Light" : "Dark");
        themeToggleButton.setAccessibleText(ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }

    private void handleRememberMe(String email, String password) {
        if (rememberMeCheckBox.isSelected()) {
            prefs.put(PREF_EMAIL_KEY, email);
            prefs.put(PREF_PASS_KEY, password);
            prefs.putBoolean(PREF_REMEMBER_KEY, true);
        } else {
            prefs.remove(PREF_EMAIL_KEY);
            prefs.remove(PREF_PASS_KEY);
            prefs.putBoolean(PREF_REMEMBER_KEY, false);
        }
    }
}
