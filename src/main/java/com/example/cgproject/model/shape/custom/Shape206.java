package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape206 extends Group implements CustomShape {

  private final Polygon trapezoid = new Polygon();

  public Shape206(double startX, double startY) {
    trapezoid.setFill(Color.LIGHTBLUE);
    trapezoid.setStroke(Color.BLACK);
    this.getChildren().add(trapezoid);
    updateShape(startX, startY, 100, 80);
  }

  public void updateShape(double startX, double startY, double width, double height) {
    trapezoid.getPoints().setAll(
        startX, startY + height,
        startX + width, startY + height,
        startX + width + 20, startY,
        startX - 20, startY
    );

    double centerX = (startX + (startX + width) + (startX + width + 20) + (startX - 20)) / 4;
    double centerY = (startY + height + startY + height + startY + startY) / 4;

    double rightMiddleX = (startX + width + startX + width + 20) / 2;
    double rightMiddleY = (startY + height + startY) / 2;

    Line line1 = new Line(startX, startY + height, centerX, centerY);
    Line line2 = new Line(centerX, centerY, rightMiddleX, rightMiddleY);
    Line line3 = new Line(centerX, centerY, (startX + width / 2), startY);

    this.getChildren().setAll(trapezoid, line1, line2, line3);
  }

  @Override
  public void changeColor(Color color) {
    trapezoid.setFill(color);
  }
}
