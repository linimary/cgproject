package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;

public class Shape212 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Ellipse ellipse;
  private final Line horizontalLine;
  private final Line verticalLine1;
  private final Line verticalLine2;

  public Shape212(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    ellipse = new Ellipse();
    ellipse.setFill(Color.LIGHTBLUE);
    ellipse.setStroke(Color.BLACK);

    horizontalLine = new Line();
    verticalLine1 = new Line();
    verticalLine2 = new Line();

    getChildren().addAll(ellipse, horizontalLine, verticalLine1, verticalLine2);

    update(startX + 100, startY + 100);
  }

  public void update(double endX, double endY) {
    double radiusX = Math.abs(endX - startX - 10) / 2;
    double radiusY = Math.abs(endY - startY) / 2;
    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    ellipse.setCenterX(centerX);
    ellipse.setCenterY(centerY);
    ellipse.setRadiusX(radiusX);
    ellipse.setRadiusY(radiusY);

    verticalLine1.setStartX(centerX - radiusX);
    verticalLine1.setStartY(centerY - radiusY);
    verticalLine1.setEndX(centerX - radiusX);
    verticalLine1.setEndY(centerY + radiusY);

    verticalLine2.setStartX(centerX + radiusX);
    verticalLine2.setStartY(centerY - radiusY);
    verticalLine2.setEndX(centerX + radiusX);
    verticalLine2.setEndY(centerY + radiusY);

    horizontalLine.setStartX(centerX - radiusX);
    horizontalLine.setStartY(centerY);
    horizontalLine.setEndX(centerX + radiusX);
    horizontalLine.setEndY(centerY);
  }

  @Override
  public void changeColor(Color color) {
    ellipse.setFill(color);
  }
}