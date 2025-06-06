package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class Shape264 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Rectangle rectangle;
  private final Line diagonal1;
  private final Line diagonal2;

  public Shape264(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    rectangle = new Rectangle();
    rectangle.setFill(Color.LIGHTBLUE);
    rectangle.setStroke(Color.BLACK);

    diagonal1 = new Line();
    diagonal2 = new Line();

    diagonal1.setStroke(Color.BLACK);
    diagonal2.setStroke(Color.BLACK);

    getChildren().addAll(rectangle, diagonal1, diagonal2);

    update(startX + 150, startY + 90);
  }

  public void update(double endX, double endY) {
    double width = Math.abs(endX - startX);
    double height = Math.abs(endY - startY);

    rectangle.setX(Math.min(startX, endX));
    rectangle.setY(Math.min(startY, endY));
    rectangle.setWidth(width);
    rectangle.setHeight(height);

    double x1 = Math.min(startX, endX);
    double y1 = Math.min(startY, endY);
    double x2 = Math.max(startX, endX);
    double y2 = Math.max(startY, endY);

    diagonal1.setStartX(x1);
    diagonal1.setStartY(y1);
    diagonal1.setEndX(x2);
    diagonal1.setEndY(y2);

    diagonal2.setStartX(x2);
    diagonal2.setStartY(y1);
    diagonal2.setEndX(x1);
    diagonal2.setEndY(y2);
  }

  @Override
  public void changeColor(Color color) {
    rectangle.setFill(color);
  }
}
