module com.example.choicebox {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.choicebox to javafx.fxml;
    exports com.example.choicebox;
}