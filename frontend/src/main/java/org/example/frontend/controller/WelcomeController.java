// Drives the welcome carousel view and theme toggle.
package org.example.frontend.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.HBox;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


// Handles user interaction on the welcome screen.
public class WelcomeController {

    private static final double SLIDE_WIDTH = 1280;
    private static final double SLIDE_HEIGHT = 720;
    private static final String image1 = "/org/example/frontend/images/imageSlide1.png";
    private static final String image2 = "/org/example/frontend/images/imageSlide2.png";
    private static final String image3 = "/org/example/frontend/images/imageSlide3.png";
    @FXML
    private ImageView heroImage;
    @FXML
    private Button prevBtn;
    @FXML
    private Button nextBtn;
    @FXML
    private Button proceedBtn;
    @FXML
    private HBox dotContainer;
    @FXML
    private Button themeToggleButton;

    private final List<Image> slides = new ArrayList<>();
    private int currentIndex;

    @FXML
    // Prepares slides, dots, and initial state once the view loads.
    private void initialize() {
        buildSlides();
        buildDots();
        updateSlide();

        prevBtn.setOnAction(event -> showPrevious());
        nextBtn.setOnAction(event -> showNext());
        proceedBtn.setOnAction(event -> handleProceed());

        Platform.runLater(this::syncThemeToggleIcon);
    }

    @FXML
    // Switches between the light and dark theme when invoked.
    private void handleThemeToggle() {
        if (themeToggleButton.getScene() != null) {
            ThemeManager.toggleTheme(themeToggleButton.getScene());
            syncThemeToggleIcon();
        }
    }

    @FXML
    // Moves the user from the welcome view to the login screen.
    private void handleProceed() {
        try {
            SceneManager.switcher(Scenes.login());
        } catch (IOException e) {
            throw new RuntimeException("Unable to load login scene", e);
        }
    }

    // Navigates to the previous slide in the carousel.
    private void showPrevious() {
        currentIndex = (currentIndex - 1 + slides.size()) % slides.size();
        updateSlide();
    }

    // Advances to the next slide in the carousel.
    private void showNext() {
        currentIndex = (currentIndex + 1) % slides.size();
        updateSlide();
    }

    // Renders the active slide and updates the navigation dots.
    private void updateSlide() {
        heroImage.setImage(slides.get(currentIndex));
        updateDots();
        prevBtn.setDisable(slides.size() <= 1);
        nextBtn.setDisable(slides.size() <= 1);
    }

    // Loads the static hero images bundled with the application.
    private void buildSlides() {
        slides.clear();

        slides.add(loadImage(image1));
        slides.add(loadImage(image2));
        slides.add(loadImage(image3));
    }

    // Retrieves an image from the packaged resources, falling back to blank if missing.
    private Image loadImage(String path) {
        try {
            return new Image(getClass().getResource(path).toExternalForm(), SLIDE_WIDTH, SLIDE_HEIGHT, true, true);
        } catch (NullPointerException e) {
            System.err.println("Image not found: " + path);
            return new WritableImage((int) SLIDE_WIDTH, (int) SLIDE_HEIGHT);
        }
    }


    // Creates dot indicators to reflect the current slide index.
    private void buildDots() {
        dotContainer.getChildren().clear();
        for (int i = 0; i < slides.size(); i++) {
            Label dot = new Label("●");
            dot.getStyleClass().add("slide-dot");
            dotContainer.getChildren().add(dot);
        }
    }

    // Updates each dot to reflect whether it is active.
    private void updateDots() {
        for (int i = 0; i < dotContainer.getChildren().size(); i++) {
            if (dotContainer.getChildren().get(i) instanceof Label dot) {
                dot.setText(i == currentIndex ? "●" : "○");
                dot.getStyleClass().removeAll("slide-dot-active", "slide-dot-inactive");
                dot.getStyleClass().add(i == currentIndex ? "slide-dot-active" : "slide-dot-inactive");
            }
        }
    }

    // Updates the toggle button text to match the active theme.
    private void syncThemeToggleIcon() {
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "Light" : "Dark");
        themeToggleButton.setAccessibleText(ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }
}
