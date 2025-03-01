module com.example.cgproject {
    requires javafx.controls;
    requires javafx.fxml;
  requires org.kordamp.ikonli.javafx;
  requires org.kordamp.ikonli.fontawesome5;

  opens com.example.cgproject to javafx.fxml;
    exports com.example.cgproject;
}