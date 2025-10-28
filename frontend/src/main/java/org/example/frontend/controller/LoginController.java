package org.example.frontend.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.frontend.util.SceneManager;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private CheckBox rememberMeCheckBox;


    public static void switchToLogin() throws IOException {

    }
    public void login(ActionEvent actionEvent) {
    }

    public void handleForgotPassword(ActionEvent actionEvent) {
    }



    public static void switchToRegisterViewAS()throws IOException {
    }

    public void switchToRegisterView() throws IOException {
        switchToRegisterViewAS();
    }
}
