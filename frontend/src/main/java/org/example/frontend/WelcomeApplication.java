package org.example.frontend;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;

import java.io.IOException;

public class WelcomeApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.initialize(stage);
        SceneManager.switcher(Scenes.welcome());
    }


}
