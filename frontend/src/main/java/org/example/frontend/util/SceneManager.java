// Controls scene loading and switching within the JavaFX client.
package org.example.frontend.util;

import javafx.animation.FadeTransition;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

import org.example.frontend.theme.ThemeManager;

// Utility for managing the primary stage and view transitions.
public class SceneManager {
    private static Stage stage;
    private static boolean stageInitialized;

    private SceneManager() {
    }

    // Captures the primary stage so future transitions can reuse it.
    public static void initialize(Stage primaryStage) {
        stage = primaryStage;
        stageInitialized = false;
    }

    // Replaces the active scene based on the provided specification.
    public static void switcher(SceneSpecs specs) throws IOException {
        if (stage == null) {
            throw new IllegalStateException("SceneManager.initialize must be called before switching scenes");
        }
        FXMLLoader loader = new FXMLLoader(
                SceneManager.class.getResource("/org/example/frontend/views/" + specs.getViewName() + ".fxml")
        );

        Scene scene = new Scene(loader.load(), specs.getWidth(), specs.getHeight());
        scene.setFill(specs.getBackgroundColor());

        // Apply CSS or theme
        String baseStylesheet = ThemeManager.getBaseStylesheet();
        if (!scene.getStylesheets().contains(baseStylesheet)) {
            scene.getStylesheets().add(baseStylesheet);
        }
        if (specs.getThemeStylesheet() != null) {
            String stylesheet = specs.getThemeStylesheet();
            String resolved = stylesheet.startsWith("/") || !stylesheet.contains(":/")
                    ? SceneManager.class.getResource(stylesheet).toExternalForm()
                    : stylesheet;
            if (!scene.getStylesheets().contains(resolved)) {
                scene.getStylesheets().add(resolved);
            }
        }
        if (specs.getCustomCssPath() != null) {
            String resolved = SceneManager.class.getResource(specs.getCustomCssPath()).toExternalForm();
            if (!scene.getStylesheets().contains(resolved)) {
                scene.getStylesheets().add(resolved);
            }
        }

        // Configure stage state on first load.
        if (!stageInitialized) {
            stage.initStyle(specs.getStageStyle());
            stageInitialized = true;
        }
        stage.setTitle(specs.getTitle());
        stage.setResizable(specs.isResizable());
        stage.setFullScreen(specs.isFullscreen());
        stage.setScene(scene);

        // Pass data to controller when supported.
        Object controller = loader.getController();
        if (controller != null && specs.getControllerData() != null) {
            try {
                controller.getClass().getMethod("setData", Object.class)
                        .invoke(controller, specs.getControllerData());
            } catch (NoSuchMethodException ignored) {}
            catch (Exception e) { e.printStackTrace(); }
        }

        // Trigger fade animation when requested.
        if (specs.isEnableTransition() && "fade".equalsIgnoreCase(specs.getTransitionType())) {
            FadeTransition ft = new FadeTransition(specs.getTransitionDuration(), scene.getRoot());
            ft.setFromValue(0.0);
            ft.setToValue(1.0);
            ft.play();
        }

        // Display the updated scene and apply theming.
        stage.show();

        ThemeManager.applyTheme(scene);

        // Notify listener once the scene has loaded.
        if (specs.getOnLoadedCallback() != null) {
            specs.getOnLoadedCallback().accept(controller);
        }
    }
    // Loads a partial view for embedding within other layouts.
    public static Node loadPartial(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            Node node = loader.load();
            return node;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}
