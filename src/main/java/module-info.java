module com.example.cgproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cgproject to javafx.fxml;
    exports com.example.cgproject;
}