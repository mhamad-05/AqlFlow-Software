package org.example.frontend.controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.frontend.client.AuthClient;
import org.example.frontend.model.UserModel;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;

import java.io.IOException;

public class RegisterController {
    private AuthClient authClient;
    @FXML
    private ChoiceBox<String> companySizeChoice;
    @FXML
    private TextField industryField;
    @FXML
    private TextField companyNameField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField websiteField;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private CheckBox termsCheckBox;
    @FXML
    private Hyperlink loginLink;
    @FXML
    private Button themeToggleButton;

    @FXML
    private void initialize() {
        companySizeChoice.setItems(FXCollections.observableArrayList(
                "1 - 10",
                "11 - 50",
                "51 - 200",
                "201 - 1,000",
                "1,000+"
        ));
        companySizeChoice.getSelectionModel().selectFirst();
        Platform.runLater(this::syncThemeToggleIcon);
    }

    @FXML
    private void handleRegister() throws IOException {
        authClient = new AuthClient();

        authClient.register(new UserModel( industryField.getText(), emailField.getText(), passwordField.getText(), "HR"));
        SceneManager.switcher(Scenes.home());
    }

    @FXML
    private void handleSwitchToLogin() {
        try {
            SceneManager.switcher(Scenes.login());
        } catch (IOException e) {
            throw new RuntimeException("Unable to open login view", e);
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
