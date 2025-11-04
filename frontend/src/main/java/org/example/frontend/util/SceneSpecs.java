// Describes configuration details for loading JavaFX scenes.
package org.example.frontend.util;

import javafx.scene.paint.Color;
import javafx.stage.StageStyle;
import javafx.stage.Modality;
import javafx.scene.input.KeyCombination;
import java.util.function.Consumer;
import javafx.util.Duration;

// Holds scene metadata that SceneManager uses to initialize views.
public class SceneSpecs {
    private final String viewName;
    private final String title;
    private final int width;
    private final int height;

    // Stage and window behavior.
    private final boolean resizable;
    private final boolean fullscreen;
    private final StageStyle stageStyle;
    private final Modality modality;
    private final KeyCombination fullscreenExitKey;

    // Style and visual presentation details.
    private final Color backgroundColor;
    private final String themeStylesheet;
    private final String customCssPath;

    // Animation and transition metadata.
    private final boolean enableTransition;
    private final Duration transitionDuration;
    private final String transitionType; // fade, slide, zoom...

    // Controller configuration hooks.
    private final Object controllerData;
    private final Consumer<Object> onLoadedCallback;

    // Builder pattern for flexibility.
    private SceneSpecs(Builder builder) {
        this.viewName = builder.viewName;
        this.title = builder.title;
        this.width = builder.width;
        this.height = builder.height;
        this.resizable = builder.resizable;
        this.fullscreen = builder.fullscreen;
        this.stageStyle = builder.stageStyle;
        this.modality = builder.modality;
        this.fullscreenExitKey = builder.fullscreenExitKey;
        this.backgroundColor = builder.backgroundColor;
        this.themeStylesheet = builder.themeStylesheet;
        this.customCssPath = builder.customCssPath;
        this.enableTransition = builder.enableTransition;
        this.transitionDuration = builder.transitionDuration;
        this.transitionType = builder.transitionType;
        this.controllerData = builder.controllerData;
        this.onLoadedCallback = builder.onLoadedCallback;
    }

    // Accessors for the stored configuration.
    public String getViewName() { return viewName; }
    public String getTitle() { return title; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean isResizable() { return resizable; }
    public boolean isFullscreen() { return fullscreen; }
    public StageStyle getStageStyle() { return stageStyle; }
    public Modality getModality() { return modality; }
    public KeyCombination getFullscreenExitKey() { return fullscreenExitKey; }
    public Color getBackgroundColor() { return backgroundColor; }
    public String getThemeStylesheet() { return themeStylesheet; }
    public String getCustomCssPath() { return customCssPath; }
    public boolean isEnableTransition() { return enableTransition; }
    public Duration getTransitionDuration() { return transitionDuration; }
    public String getTransitionType() { return transitionType; }
    public Object getControllerData() { return controllerData; }
    public Consumer<Object> getOnLoadedCallback() { return onLoadedCallback; }

    // Fluent builder used to assemble the configuration.
    public static class Builder {
        private String viewName;
        private String title = "";
        private int width = 800;
        private int height = 600;
        private boolean resizable = true;
        private boolean fullscreen = false;
        private StageStyle stageStyle = StageStyle.DECORATED;
        private Modality modality = Modality.NONE;
        private KeyCombination fullscreenExitKey = KeyCombination.valueOf("ESCAPE");
        private Color backgroundColor = Color.WHITE;
        private String themeStylesheet;
        private String customCssPath;
        private boolean enableTransition = false;
        private Duration transitionDuration = Duration.millis(300);
        private String transitionType = "fade";
        private Object controllerData;
        private Consumer<Object> onLoadedCallback;

        public Builder(String viewName) {
            this.viewName = viewName;
        }

        // Builder setters for optional attributes.
        public Builder title(String title) { this.title = title; return this; }
        public Builder size(int width, int height) { this.width = width; this.height = height; return this; }
        public Builder resizable(boolean resizable) { this.resizable = resizable; return this; }
        public Builder fullscreen(boolean fullscreen) { this.fullscreen = fullscreen; return this; }
        public Builder stageStyle(StageStyle style) { this.stageStyle = style; return this; }
        public Builder modality(Modality modality) { this.modality = modality; return this; }
        public Builder backgroundColor(Color color) { this.backgroundColor = color; return this; }
        public Builder theme(String stylesheet) { this.themeStylesheet = stylesheet; return this; }
        public Builder css(String path) { this.customCssPath = path; return this; }
        public Builder withTransition(String type, Duration duration) {
            this.enableTransition = true;
            this.transitionType = type;
            this.transitionDuration = duration;
            return this;
        }
        public Builder controllerData(Object data) { this.controllerData = data; return this; }
        public Builder onLoaded(Consumer<Object> callback) { this.onLoadedCallback = callback; return this; }

        public SceneSpecs build() { return new SceneSpecs(this); }
    }
}
