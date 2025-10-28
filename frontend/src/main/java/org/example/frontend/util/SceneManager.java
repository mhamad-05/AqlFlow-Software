package org.example.frontend.util;

import javafx.animation.FadeTransition;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class SceneManager {
    private static final Stage stage = new Stage();

    public static void switcher(SceneSpecs specs) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                SceneManager.class.getResource("/org/example/frontend/views/" + specs.getViewName() + ".fxml")
        );

        Scene scene = new Scene(loader.load(), specs.getWidth(), specs.getHeight());
        scene.setFill(specs.getBackgroundColor());

        // Apply CSS or theme
        if (specs.getThemeStylesheet() != null)
            scene.getStylesheets().add(specs.getThemeStylesheet());
        if (specs.getCustomCssPath() != null)
            scene.getStylesheets().add(SceneManager.class.getResource(specs.getCustomCssPath()).toExternalForm());

        // Setup stage
        stage.initStyle(specs.getStageStyle());
        stage.setTitle(specs.getTitle());
        stage.setResizable(specs.isResizable());
        stage.setScene(scene);

        // Pass data to controller (if needed)
        Object controller = loader.getController();
        if (controller != null && specs.getControllerData() != null) {
            try {
                controller.getClass().getMethod("setData", Object.class)
                        .invoke(controller, specs.getControllerData());
            } catch (NoSuchMethodException ignored) {}
            catch (Exception e) { e.printStackTrace(); }
        }

        // Animation
        if (specs.isEnableTransition() && "fade".equalsIgnoreCase(specs.getTransitionType())) {
            FadeTransition ft = new FadeTransition(specs.getTransitionDuration(), scene.getRoot());
            ft.setFromValue(0.0);
            ft.setToValue(1.0);
            ft.play();
        }

        // Show stage
        stage.show();

        // Callback
        if (specs.getOnLoadedCallback() != null)
            specs.getOnLoadedCallback().accept(controller);
    }
}
