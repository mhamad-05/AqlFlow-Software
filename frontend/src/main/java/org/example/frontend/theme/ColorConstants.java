package org.example.frontend.theme;

import javafx.scene.paint.Color;

import java.util.Map;

public final class ColorConstants {
    private ColorConstants() {}

    public static final Map<String, Color> LIGHT_THEME_COLORS = Map.ofEntries(
            Map.entry("-color-bg-app", Color.web("#F5F7FA")),
            Map.entry("-color-bg-surface", Color.web("#FFFFFF")),
            Map.entry("-color-bg-elevated", Color.web("#EEF2FF")),
            Map.entry("-color-border", Color.web("#E2E8F0")),
            Map.entry("-color-text-primary", Color.web("#0F172A")),
            Map.entry("-color-text-secondary", Color.web("#475569")),
            Map.entry("-color-muted", Color.web("#94A3B8")),
            Map.entry("-color-accent", Color.web("#2563EB")),
            Map.entry("-color-accent-contrast", Color.web("#F8FAFC")),
            Map.entry("-color-shadow", Color.web("#0F172A33")),
            Map.entry("-color-input-bg", Color.web("#F8FAFC"))
    );

    public static final Map<String, Color> DARK_THEME_COLORS = Map.ofEntries(
            Map.entry("-color-bg-app", Color.web("#0F172A")),
            Map.entry("-color-bg-surface", Color.web("#111827")),
            Map.entry("-color-bg-elevated", Color.web("#1E293B")),
            Map.entry("-color-border", Color.web("#1F2937")),
            Map.entry("-color-text-primary", Color.web("#E2E8F0")),
            Map.entry("-color-text-secondary", Color.web("#CBD5F5")),
            Map.entry("-color-muted", Color.web("#64748B")),
            Map.entry("-color-accent", Color.web("#3B82F6")),
            Map.entry("-color-accent-contrast", Color.web("#0B1120")),
            Map.entry("-color-shadow", Color.web("#00000066")),
            Map.entry("-color-input-bg", Color.web("#111827"))
    );
}
