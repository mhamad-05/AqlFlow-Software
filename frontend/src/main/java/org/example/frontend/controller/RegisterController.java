// Manages the registration form and account creation flow.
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
import org.example.frontend.requests.RegisterRequest;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;

import java.io.IOException;

// Collects user details and submits a registration request.
public class RegisterController {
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
        if (!passwordField.getText().equals(confirmPasswordField.getText())) {
            confirmPasswordField.clear();
            confirmPasswordField.setPromptText("Passwords do not match");
            return;
        }

        if (!termsCheckBox.isSelected()) {
            System.out.println("Please accept the terms to continue.");
            return;
        }

        String companyName = companyNameField.getText().trim();
        String industry = industryField.getText().trim();
        String phone = phoneField.getText().trim();
        String website = websiteField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();

        RegisterRequest request = new RegisterRequest();
        request.setCompanyName(companyName);
        request.setIndustry(industry);
        request.setCompanySizeChoice(resolveCompanySizeChoice(companySizeChoice.getValue()));
        request.setPhone(phone);
        request.setWebsite(website);
        request.setEmail(email);
        request.setPassword(password);
        request.setRole("ADMIN");
        request.setDepartment("General");

        UserModel registeredUser = AuthClient.register(request);

        if (registeredUser != null && registeredUser.getToken() != null) {
            SceneManager.switcher(Scenes.home());
        } else {
            System.out.println("Registration failed. Please review the provided details.");
        }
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
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "Light" : "Dark");
        themeToggleButton.setAccessibleText(ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }

    // Converts the selected company size label into an approximate employee count.
    private Integer resolveCompanySizeChoice(String selection) {
        if (selection == null) {
            return null;
        }

        return switch (selection) {
            case "1 - 10" -> 10;
            case "11 - 50" -> 50;
            case "51 - 200" -> 200;
            case "201 - 1,000" -> 1000;
            case "1,000+" -> 2000;
            default -> null;
        };
    }
}
