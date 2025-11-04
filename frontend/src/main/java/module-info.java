// Module configuration for the AqlFlow JavaFX client.
module org.example.frontend {
    // JavaFX modules
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    // Java standard modules
    requires java.sql;
    requires java.prefs;
    requires java.net.http;

    // Jackson for JSON (used in client serialization)
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires  lombok;

    // Open packages for reflection (FXML, Jackson)
    opens org.example.frontend to javafx.fxml, com.fasterxml.jackson.databind;
    opens org.example.frontend.controller to javafx.fxml, com.fasterxml.jackson.databind;
    opens org.example.frontend.model to com.fasterxml.jackson.databind;
    opens org.example.frontend.requests to com.fasterxml.jackson.databind;


    // Export packages for reusability
    exports org.example.frontend;
    exports org.example.frontend.util;

    // Allow FXML to access utility classes
    opens org.example.frontend.util to javafx.fxml;
}
