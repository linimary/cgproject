package com.example.cgproject.processor;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javax.imageio.ImageIO;

public class ImageProcessor {

  private static final Logger logger = Logger.getLogger(ImageProcessor.class.getName());

  public void importImage(Pane pane, String imagePath) {
    var image = new Image(imagePath);
    var imageView = new ImageView(image);

    imageView.setFitWidth(400);
    imageView.setFitHeight(300);
    imageView.setPreserveRatio(true);
    pane.getChildren().add(imageView);

    setContextMenu(imageView, pane);
  }

  public void chooseAndImportImage(Pane pane) {
    var fileChooser = new FileChooser();

    fileChooser.getExtensionFilters().addAll(
        new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
    );

    var selectedFile = fileChooser.showOpenDialog(pane.getScene().getWindow());
    if (selectedFile != null) {
      String imagePath = selectedFile.toURI().toString();
      importImage(pane, imagePath);
    }
  }

  public void exportPaneToImage(Pane pane) {
    var image = pane.snapshot(new SnapshotParameters(), null);
    var fileChooser = new FileChooser();

    fileChooser.getExtensionFilters()
        .add(new FileChooser.ExtensionFilter("PNG files (*.png)", "*.png"));

    var file = fileChooser.showSaveDialog(pane.getScene().getWindow());

    if (file != null) {
      try {
        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
      } catch (IOException e) {
        logger.log(Level.SEVERE, "Failed to export pane to image", e);
        showErrorDialog("Failed to export pane to image: " + e.getMessage());
      }
    }
  }

  private void setContextMenu(ImageView imageView, Pane pane) {
    var contextMenu = new ContextMenu();
    var deleteItem = new MenuItem("Delete");

    deleteItem.setOnAction(event -> {
      pane.getChildren().remove(imageView);
    });

    contextMenu.getItems().add(deleteItem);
    imageView.setOnContextMenuRequested(
        event -> contextMenu.show(imageView, event.getScreenX(), event.getScreenY()));
  }

  private void showErrorDialog(String message) {
    var alert = new Alert(AlertType.ERROR);
    alert.setTitle("Error");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}
