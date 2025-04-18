package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

public class Shape2 extends Group {

  private final double startX;
  private final double startY;

  private final Circle circle;
  private final Line horizontalLine;
  private final Line verticalLine1;
  private final Line verticalLine2;

  public Shape2(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    circle = new Circle();
    circle.setFill(Color.LIGHTBLUE);
    circle.setStroke(Color.BLACK);

    horizontalLine = new Line();
    verticalLine1 = new Line();
    verticalLine2 = new Line();

    getChildren().addAll(circle, horizontalLine, verticalLine1, verticalLine2);

    update(startX + 100, startY + 100);
  }

  public void update(double endX, double endY) {
    double radius = Math.min(Math.abs(endX - startX), Math.abs(endY - startY)) / 2;
    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    circle.setCenterX(centerX);
    circle.setCenterY(centerY);
    circle.setRadius(radius);

    verticalLine1.setStartX(centerX - radius);
    verticalLine1.setStartY(centerY - radius);
    verticalLine1.setEndX(centerX - radius);
    verticalLine1.setEndY(centerY + radius);

    verticalLine2.setStartX(centerX + radius);
    verticalLine2.setStartY(centerY - radius);
    verticalLine2.setEndX(centerX + radius);
    verticalLine2.setEndY(centerY + radius);

    horizontalLine.setStartX(centerX - radius);
    horizontalLine.setStartY(centerY);
    horizontalLine.setEndX(centerX + radius);
    horizontalLine.setEndY(centerY);
  }
}