package com.example.cgproject.processor;

import javafx.scene.Group;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Pane;

public class CustomShapeProcessor {

  public void setContextMenu(Group customShape, Pane pane) {
    var contextMenu = new ContextMenu();

    var deleteItem = new MenuItem("Delete");
    deleteItem.setOnAction(event -> pane.getChildren().remove(customShape));

    contextMenu.getItems().addAll(deleteItem);

    customShape.setOnContextMenuRequested(
        event -> contextMenu.show(customShape, event.getScreenX(), event.getScreenY()));
  }
}
