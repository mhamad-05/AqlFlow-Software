// Initializes the initial scene for the desktop client.
package org.example.frontend;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.frontend.util.SceneManager;
import org.example.frontend.util.Scenes;

import java.io.IOException;

// JavaFX Application responsible for showing the first screen.
public class WelcomeApplication extends Application {
    @Override
    // Sets up the stage and shows the welcome scene.
    public void start(Stage stage) throws IOException {
        SceneManager.initialize(stage);
        SceneManager.switcher(Scenes.welcome());
    }


}
