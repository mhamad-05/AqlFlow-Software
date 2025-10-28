package org.example.frontend;

import javafx.application.Application;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.frontend.theme.ThemeManager;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.SceneSpecs;

import java.io.IOException;

public class WelcomeApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        SceneSpecs welcome = new SceneSpecs.Builder("welcome-view")
                .title("Welcome!")
                .size(1280, 720)
                .resizable(false)
                .backgroundColor(Color.web("#F5F7FA"))
                .css("/org/example/frontend/styles/welcome-view-style.css")
                .withTransition("fade", Duration.millis(400))
                .controllerData("Welcome Ali!")
                .onLoaded(controller -> System.out.println("Scene loaded!"))
                .build();

        SceneManager.switcher(welcome);
        ThemeManager.applyTheme(welcome);

    }


}
