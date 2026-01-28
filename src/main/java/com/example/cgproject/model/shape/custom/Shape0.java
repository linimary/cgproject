package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape0 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Polygon triangle = new Polygon();
  private final Line line1 = new Line();
  private final Line line2 = new Line();
  private final Line line3 = new Line();

  public Shape0(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    triangle.setFill(Color.LIGHTBLUE);
    triangle.setStroke(Color.BLACK);
    triangle.setStrokeWidth(1);

    this.getChildren().addAll(triangle, line1, line2, line3);

    update(startX + 200, startY + 200);
  }

  public void update(double endX, double endY) {
    triangle.getPoints().clear();

    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    triangle.getPoints().addAll(
        centerX, startY,
        startX, endY,
        endX, endY
    );

    line1.setStartX(centerX);
    line1.setStartY(centerY);
    line1.setEndX(startX);
    line1.setEndY(endY);

    line2.setStartX(centerX);
    line2.setStartY(centerY);
    line2.setEndX(endX);
    line2.setEndY(endY);

    line3.setStartX(centerX);
    line3.setStartY(centerY);
    line3.setEndX(centerX);
    line3.setEndY(startY);
  }

  public void changeColor(Color color) {
    triangle.setFill(color);
  }
}
