module com.example.cgproject {
    requires javafx.controls;
    requires javafx.fxml;
  requires org.kordamp.ikonli.javafx;
  requires org.kordamp.ikonli.fontawesome5;
  requires java.desktop;
  requires javafx.swing;
  requires java.logging;

  opens com.example.cgproject to javafx.fxml;
    exports com.example.cgproject;
}