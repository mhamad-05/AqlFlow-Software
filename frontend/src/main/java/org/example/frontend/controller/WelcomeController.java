package org.example.frontend.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WelcomeController {

    private static final double SLIDE_WIDTH = 1280;
    private static final double SLIDE_HEIGHT = 720;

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
    private void handleThemeToggle() {
        if (themeToggleButton.getScene() != null) {
            ThemeManager.toggleTheme(themeToggleButton.getScene());
            syncThemeToggleIcon();
        }
    }

    @FXML
    private void handleProceed() {
        try {
            SceneManager.switcher(Scenes.login());
        } catch (IOException e) {
            throw new RuntimeException("Unable to load login scene", e);
        }
    }

    private void showPrevious() {
        currentIndex = (currentIndex - 1 + slides.size()) % slides.size();
        updateSlide();
    }

    private void showNext() {
        currentIndex = (currentIndex + 1) % slides.size();
        updateSlide();
    }

    private void updateSlide() {
        heroImage.setImage(slides.get(currentIndex));
        updateDots();
        prevBtn.setDisable(slides.size() <= 1);
        nextBtn.setDisable(slides.size() <= 1);
    }

    private void buildSlides() {
        slides.clear();
        slides.add(createSlide("Automate workflows", "Orchestrate approvals and tasks with drag-and-drop builders.",
                Color.web("#2563EB"), Color.web("#60A5FA")));
        slides.add(createSlide("Monitor performance", "Dashboards keep teams aligned with real-time insights.",
                Color.web("#7C3AED"), Color.web("#A855F7")));
        slides.add(createSlide("Collaborate instantly", "Bring conversations, docs, and data into one workspace.",
                Color.web("#10B981"), Color.web("#34D399")));
    }

    private void buildDots() {
        dotContainer.getChildren().clear();
        for (int i = 0; i < slides.size(); i++) {
            Label dot = new Label("●");
            dot.getStyleClass().add("slide-dot");
            dotContainer.getChildren().add(dot);
        }
    }

    private void updateDots() {
        for (int i = 0; i < dotContainer.getChildren().size(); i++) {
            if (dotContainer.getChildren().get(i) instanceof Label dot) {
                dot.setText(i == currentIndex ? "●" : "○");
                dot.getStyleClass().removeAll("slide-dot-active", "slide-dot-inactive");
                dot.getStyleClass().add(i == currentIndex ? "slide-dot-active" : "slide-dot-inactive");
            }
        }
    }

    private void syncThemeToggleIcon() {
        themeToggleButton.setText(ThemeManager.isDarkMode() ? "\uD83C\uDF1E" : "🌙");
        themeToggleButton.setAccessibleText(ThemeManager.isDarkMode() ? "Switch to light theme" : "Switch to dark theme");
    }

    private Image createSlide(String title, String description, Color primary, Color secondary) {
        Canvas canvas = new Canvas(SLIDE_WIDTH, SLIDE_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(primary);
        gc.fillRoundRect(0, 0, SLIDE_WIDTH, SLIDE_HEIGHT, 64, 64);

        gc.setFill(secondary.deriveColor(0, 1, 1, 0.65));
        gc.fillOval(SLIDE_WIDTH * 0.55, SLIDE_HEIGHT * 0.1, SLIDE_WIDTH * 0.4, SLIDE_HEIGHT * 0.5);

        gc.setFill(Color.rgb(255, 255, 255, 0.9));
        gc.fillRoundRect(SLIDE_WIDTH * 0.08, SLIDE_HEIGHT * 0.15, SLIDE_WIDTH * 0.38, SLIDE_HEIGHT * 0.6, 48, 48);

        gc.setFill(primary);
        gc.setFont(Font.font("Inter", FontWeight.BOLD, 72));
        gc.fillText(title, SLIDE_WIDTH * 0.12, SLIDE_HEIGHT * 0.38);

        gc.setFill(Color.rgb(255, 255, 255, 0.92));
        gc.setFont(Font.font("Inter", FontWeight.MEDIUM, 32));
        gc.fillText(description, SLIDE_WIDTH * 0.12, SLIDE_HEIGHT * 0.52, SLIDE_WIDTH * 0.38);

        WritableImage snapshot = new WritableImage((int) SLIDE_WIDTH, (int) SLIDE_HEIGHT);
        canvas.snapshot(null, snapshot);
        return snapshot;
    }
}
