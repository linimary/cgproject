package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.transform.Rotate;

public class Shape275 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Circle circle;
  private final Line horizontalLine;
  private final Line verticalLine1;
  private final Line verticalLine2;
  private final Line verticalLine3;

  public Shape275(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    circle = new Circle();
    circle.setFill(Color.LIGHTBLUE);
    circle.setStroke(Color.BLACK);

    horizontalLine = new Line();
    verticalLine1 = new Line();
    verticalLine2 = new Line();
    verticalLine3 = new Line();

    getChildren().addAll(circle, horizontalLine, verticalLine1, verticalLine2, verticalLine3);

    update(startX + 100, startY + 100);

    double centerX = (startX + startX + 100) / 2;
    double centerY = (startY + startY + 100) / 2;
    Rotate rotate = new Rotate(90, centerX, centerY);
    getTransforms().add(rotate);
  }

  public void update(double endX, double endY) {
    double radius = Math.min(Math.abs(endX - startX), Math.abs(endY - startY)) / 2;
    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    circle.setCenterX(centerX);
    circle.setCenterY(centerY);
    circle.setRadius(radius);

    horizontalLine.setStartX(centerX - radius);
    horizontalLine.setStartY(centerY);
    horizontalLine.setEndX(centerX + radius);
    horizontalLine.setEndY(centerY);

    verticalLine2.setStartX(centerX);
    verticalLine2.setStartY(centerY - radius);
    verticalLine2.setEndX(centerX);
    verticalLine2.setEndY(centerY + radius);

    double verticalLineLength = radius * 1.5 * 0.9;

    double spacing = radius * 0.75;

    verticalLine1.setStartX(centerX - spacing);
    verticalLine1.setStartY(centerY - verticalLineLength / 2);
    verticalLine1.setEndX(centerX - spacing);
    verticalLine1.setEndY(centerY + verticalLineLength / 2);

    verticalLine3.setStartX(centerX + spacing);
    verticalLine3.setStartY(centerY - verticalLineLength / 2);
    verticalLine3.setEndX(centerX + spacing);
    verticalLine3.setEndY(centerY + verticalLineLength / 2);
  }

  @Override
  public void changeColor(Color color) {
    circle.setFill(color);
  }
}
