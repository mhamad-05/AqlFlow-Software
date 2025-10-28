package org.example.frontend.theme;

import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.layout.Region;

public class ThemeManager {
    private static boolean darkMode = false;

    public static void applyTheme(Scene scene) {
        Region root = (Region) scene.getRoot();

        if (darkMode) {
            root.setStyle(String.format("""
                -fx-background-color: %s;
                -fx-text-fill: %s;
                -fx-accent: %s;
            """,
                    toHex(ColorConstants.DARK_BACKGROUND),
                    toHex(ColorConstants.DARK_TEXT_PRIMARY),
                    toHex(ColorConstants.DARK_ACCENT)
            ));
        } else {
            root.setStyle(String.format("""
                -fx-background-color: %s;
                -fx-text-fill: %s;
                -fx-accent: %s;
            """,
                    toHex(ColorConstants.LIGHT_BACKGROUND),
                    toHex(ColorConstants.LIGHT_TEXT_PRIMARY),
                    toHex(ColorConstants.LIGHT_ACCENT)
            ));
        }
    }

    public static void toggleTheme(Scene scene) {
        darkMode = !darkMode;
        applyTheme(scene);
    }

    public static boolean isDarkMode() {
        return darkMode;
    }

    private static String toHex(Color color) {
        return String.format("#%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255));
    }
}
