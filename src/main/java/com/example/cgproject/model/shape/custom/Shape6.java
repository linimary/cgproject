package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape6 extends Group implements CustomShape {

  private final Polygon trapezoid = new Polygon();
  private final Line line1 = new Line();
  private final Line line2 = new Line();
  private final Line line3 = new Line();

  private double width = 80;
  private double height = 60;

  public Shape6(double startX, double startY) {
    trapezoid.setFill(Color.LIGHTBLUE);
    trapezoid.setStroke(Color.BLACK);

    this.getChildren().addAll(trapezoid, line1, line2, line3);

    update(startX, startY, width, height);
  }

  public void update(double startX, double startY, double width, double height) {
    this.width = width;
    this.height = height;

    double topWidth = width - 20;
    double bottomWidth = width + 20;

    trapezoid.getPoints().setAll(
        startX, startY,
        startX + topWidth, startY,
        startX + 85, startY + height,
        startX - 20, startY + height
    );

    double centerX = (startX + (startX + topWidth) + (startX + bottomWidth) + (startX - 40)) / 4;
    double centerY = (startY + startY + (startY + height) + (startY + height)) / 4;

    double rightMiddleX = (startX + topWidth + startX + bottomWidth) / 2;
    double rightMiddleY = (startY + startY + height) / 2;

    line1.setStartX(startX);
    line1.setStartY(startY);
    line1.setEndX(centerX);
    line1.setEndY(centerY);

    line2.setStartX(centerX);
    line2.setStartY(centerY);
    line2.setEndX(rightMiddleX - 8);
    line2.setEndY(rightMiddleY);

    line3.setStartX(centerX);
    line3.setStartY(centerY);
    line3.setEndX(startX + (topWidth / 2));
    line3.setEndY(startY + height);
  }

  public void setDimensions(double width, double height) {
    update(0, 0, width, height);
  }

  @Override
  public void changeColor(Color color) {
    trapezoid.setFill(color);
  }
}