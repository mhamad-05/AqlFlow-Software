module org.example.frontend {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    requires java.prefs;

    // ✅ Jackson modules
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires java.net.http;



    // ✅ Open packages for FXML and Jackson reflection
    opens org.example.frontend to javafx.fxml, com.fasterxml.jackson.databind;
    opens org.example.frontend.controller to javafx.fxml, com.fasterxml.jackson.databind;
    opens org.example.frontend.model to com.fasterxml.jackson.databind;

    exports org.example.frontend;
    exports org.example.frontend.util;
    opens org.example.frontend.util to javafx.fxml;
}
