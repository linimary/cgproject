package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape240 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Polygon triangle = new Polygon();
  private final Line line1 = new Line();
  private final Line line2 = new Line();
  private final Line line3 = new Line();

  public Shape240(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    triangle.setFill(Color.LIGHTBLUE);
    triangle.setStroke(Color.BLACK);
    triangle.setStrokeWidth(1);

    this.getChildren().addAll(triangle, line1, line2, line3);

    double endX = startX + 100;
    double endY = startY + 100;
    update(endX, endY, 2.1, 0.7);
  }

  public void update(double endX, double endY, double scaleX, double scaleY) {
    triangle.getPoints().clear();

    double centerX = startX + (endX - startX) / 2;
    double centerY = startY + (endY - startY) / 2 - 10;

    triangle.getPoints().addAll(
        centerX, centerY + (endY - centerY) * scaleY,
        startX + (centerX - startX) * scaleX, startY,
        endX - (endX - centerX) * scaleX, startY
    );

    line1.setStartX(centerX);
    line1.setStartY(centerY);
    line1.setEndX(startX + (centerX - startX) * scaleX);
    line1.setEndY(startY);

    line2.setStartX(centerX);
    line2.setStartY(centerY);
    line2.setEndX(endX - (endX - centerX) * scaleX);
    line2.setEndY(startY);

    line3.setStartX(centerX);
    line3.setStartY(centerY);
    line3.setEndX(centerX);
    line3.setEndY(centerY + (endY - centerY) * scaleY);
  }

  public void changeColor(Color color) {
    triangle.setFill(color);
  }
}
