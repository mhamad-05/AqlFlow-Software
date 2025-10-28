package org.example.frontend.util;

import javafx.scene.paint.Color;
import javafx.util.Duration;
import org.example.frontend.theme.ThemeManager;

public final class Scenes {
    private static final String WELCOME_CSS = "/org/example/frontend/styles/welcome-view-style.css";
    private static final String LOGIN_CSS = "/org/example/frontend/styles/login-view-style.css";
    private static final String REGISTER_CSS = "/org/example/frontend/styles/register-view-style.css";
    private static final String HOME_CSS = "/org/example/frontend/styles/home-view-style.css";

    private Scenes() {
    }

    public static SceneSpecs welcome() {
        return new SceneSpecs.Builder("welcome-view")
                .title("Welcome to AqlFlow")
                .size(1280, 720)
                .resizable(false)
                .backgroundColor(Color.TRANSPARENT)
                .theme(ThemeManager.getBaseStylesheet())
                .css(WELCOME_CSS)
                .withTransition("fade", Duration.millis(350))
                .build();
    }

    public static SceneSpecs login() {
        return new SceneSpecs.Builder("login-view")
                .title("Sign in to AqlFlow")
                .size(1280, 720)
                .resizable(false)
                .backgroundColor(Color.TRANSPARENT)
                .theme(ThemeManager.getBaseStylesheet())
                .css(LOGIN_CSS)
                .withTransition("fade", Duration.millis(250))
                .build();
    }

    public static SceneSpecs register() {
        return new SceneSpecs.Builder("register-view")
                .title("Create your AqlFlow workspace")
                .size(1280, 720)
                .resizable(false)
                .backgroundColor(Color.TRANSPARENT)
                .theme(ThemeManager.getBaseStylesheet())
                .css(REGISTER_CSS)
                .withTransition("fade", Duration.millis(250))
                .build();
    }
    public static SceneSpecs home() {
        return new SceneSpecs.Builder("home-view")
                .title("Home")
                .size(1280, 720)
                .resizable(true)
                .backgroundColor(Color.gray(0.5))
                .theme(ThemeManager.getBaseStylesheet())
                .css(REGISTER_CSS)
                .withTransition("fade", Duration.millis(250))
                .build();
    }
}
