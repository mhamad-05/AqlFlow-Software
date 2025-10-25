module org.example.frontend {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    // 👇 Add this if not already there
    opens org.example.frontend to javafx.fxml;
    opens org.example.frontend.controller to javafx.fxml;

    exports org.example.frontend;
}
