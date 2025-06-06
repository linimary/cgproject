package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

public class Shape289 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Circle circle;
  private final Line line1;
  private final Line line2;

  public Shape289(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    circle = new Circle();
    circle.setFill(Color.LIGHTBLUE);
    circle.setStroke(Color.BLACK);

    line1 = new Line();
    line2 = new Line();

    getChildren().addAll(circle, line1, line2);

    update(startX + 100, startY + 100);
  }

  public void update(double endX, double endY) {
    double radius = Math.min(Math.abs(endX - startX), Math.abs(endY - startY)) / 2;
    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    circle.setCenterX(centerX);
    circle.setCenterY(centerY);
    circle.setRadius(radius);

    line1.setStartX(centerX - radius / Math.sqrt(2));
    line1.setStartY(centerY - radius / Math.sqrt(2));
    line1.setEndX(centerX + radius / Math.sqrt(2));
    line1.setEndY(centerY + radius / Math.sqrt(2));

    line2.setStartX(centerX - radius / Math.sqrt(2));
    line2.setStartY(centerY + radius / Math.sqrt(2));
    line2.setEndX(centerX + radius / Math.sqrt(2));
    line2.setEndY(centerY - radius / Math.sqrt(2));

    line1.setStroke(Color.BLACK);
    line2.setStroke(Color.BLACK);
  }

  @Override
  public void changeColor(Color color) {
    circle.setFill(color);
  }
}
