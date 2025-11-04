// Defines reusable color tokens for light and dark themes.
package org.example.frontend.theme;

import javafx.scene.paint.Color;

import java.util.Map;

// Utility class holding theme color mappings.
public final class ColorConstants {
    private ColorConstants() {}

    public static final Map<String, Color> LIGHT_THEME_COLORS = Map.ofEntries(
            Map.entry("-fx-background-color", Color.web("#F5F7FA")),
            Map.entry("-fx-base", Color.web("#FFFFFF")),
            Map.entry("-fx-control-inner-background", Color.web("#F8FAFC")),
            Map.entry("-fx-text-base-color", Color.web("#0F172A")),
            Map.entry("-fx-text-fill", Color.web("#0F172A")),
            Map.entry("-fx-accent", Color.web("#2563EB")),
            Map.entry("-fx-focus-color", Color.web("#2563EB")),
            Map.entry("-fx-faint-focus-color", Color.rgb(37, 99, 235, 0.25))
    );

    public static final Map<String, Color> DARK_THEME_COLORS = Map.ofEntries(
            Map.entry("-fx-background-color", Color.web("#0F172A")),
            Map.entry("-fx-base", Color.web("#111827")),
            Map.entry("-fx-control-inner-background", Color.web("#111827")),
            Map.entry("-fx-text-base-color", Color.web("#E2E8F0")),
            Map.entry("-fx-text-fill", Color.web("#E2E8F0")),
            Map.entry("-fx-accent", Color.web("#3B82F6")),
            Map.entry("-fx-focus-color", Color.web("#3B82F6")),
            Map.entry("-fx-faint-focus-color", Color.rgb(59, 130, 246, 0.35))
    );
}
