// Entry point used to bootstrap the JavaFX client.
package org.example.frontend;

import javafx.application.Application;

// Minimal wrapper around JavaFX's launch call.
public class Launcher {
    // Starts the application using the configured WelcomeApplication.
    public static void main(String[] args) {
        Application.launch(WelcomeApplication.class, args);
    }
}
