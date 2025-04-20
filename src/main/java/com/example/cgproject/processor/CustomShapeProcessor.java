package com.example.cgproject.processor;

import com.example.cgproject.model.shape.custom.CustomShape;
import javafx.scene.Group;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Pane;

public class CustomShapeProcessor {

  public void setContextMenu(Group customShape, Pane pane, ColorPicker colorPicker) {
    var contextMenu = new ContextMenu();

    var moveItem = new MenuItem("Move");
    moveItem.setOnAction(event -> {
      enableShapeDragging(customShape);
    });

    var changeColor = new MenuItem("Change Color");
    changeColor.setOnAction(event -> {
      if (customShape instanceof CustomShape) {
        ((CustomShape) customShape).changeColor(colorPicker.getValue());
      }
    });

    var deleteItem = new MenuItem("Delete");
    deleteItem.setOnAction(event -> pane.getChildren().remove(customShape));

    contextMenu.getItems().addAll(moveItem, changeColor, deleteItem);

    customShape.setOnContextMenuRequested(
        event -> contextMenu.show(customShape, event.getScreenX(), event.getScreenY()));
  }

  private void enableShapeDragging(Group customShape) {
    customShape.setOnMousePressed(event -> {
      customShape.setUserData(new double[]{event.getSceneX(), event.getSceneY()});
    });

    customShape.setOnMouseDragged(event -> {
      double[] initialPosition = (double[]) customShape.getUserData();
      double deltaX = event.getSceneX() - initialPosition[0];
      double deltaY = event.getSceneY() - initialPosition[1];

      customShape.setLayoutX(customShape.getLayoutX() + deltaX);
      customShape.setLayoutY(customShape.getLayoutY() + deltaY);

      customShape.setUserData(new double[]{event.getSceneX(), event.getSceneY()});
    });
  }
}
