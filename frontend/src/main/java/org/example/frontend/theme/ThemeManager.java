package org.example.frontend.theme;

import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.Map;

public final class ThemeManager {
    private static final String BASE_STYLESHEET = "/org/example/frontend/styles/theme-base.css";
    private static boolean darkMode = false;

    private ThemeManager() {
    }

    public static String getBaseStylesheet() {
        URL resource = ThemeManager.class.getResource(BASE_STYLESHEET);
        if (resource == null) {
            throw new IllegalStateException("Base theme stylesheet not found: " + BASE_STYLESHEET);
        }
        return resource.toExternalForm();
    }

    public static void applyTheme(Scene scene) {
        if (scene == null || !(scene.getRoot() instanceof Region root)) {
            return;
        }

        Map<String, Color> palette = darkMode
                ? ColorConstants.DARK_THEME_COLORS
                : ColorConstants.LIGHT_THEME_COLORS;

        StringBuilder styleBuilder = new StringBuilder();
        palette.forEach((key, value) -> styleBuilder.append(key)
                .append(": ")
                .append(toRgba(value))
                .append(";"));

        root.setStyle(styleBuilder.toString());
        root.getStyleClass().removeAll("theme-dark", "theme-light");
        root.getStyleClass().add(darkMode ? "theme-dark" : "theme-light");
    }

    public static void toggleTheme(Scene scene) {
        darkMode = !darkMode;
        applyTheme(scene);
    }

    public static boolean isDarkMode() {
        return darkMode;
    }

    private static String toRgba(Color color) {
        int red = (int) Math.round(color.getRed() * 255);
        int green = (int) Math.round(color.getGreen() * 255);
        int blue = (int) Math.round(color.getBlue() * 255);
        int alpha = (int) Math.round(color.getOpacity() * 255);
        return String.format("rgba(%d,%d,%d,%.3f)", red, green, blue, alpha / 255.0);
    }
}
