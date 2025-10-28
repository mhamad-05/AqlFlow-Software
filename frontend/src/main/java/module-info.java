module org.example.frontend {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    requires java.prefs;



    // 👇 Add this if not already there
    opens org.example.frontend to javafx.fxml;
    opens org.example.frontend.controller to javafx.fxml;

    exports org.example.frontend;
    exports org.example.frontend.util;
    opens org.example.frontend.util to javafx.fxml;
}
