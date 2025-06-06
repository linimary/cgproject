package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.transform.Rotate;

public class Shape237 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Circle circle;
  private final Line line1;
  private final Line line2;
  private final Line line3;

  public Shape237(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    circle = new Circle();
    circle.setFill(Color.LIGHTBLUE);
    circle.setStroke(Color.BLACK);

    line1 = new Line();
    line2 = new Line();
    line3 = new Line();

    getChildren().addAll(circle, line1, line2, line3);

    update(startX + 100, startY + 100);

    var rotate = new Rotate(90, (startX + startX + 100) / 2, (startY + startY + 100) / 2);
    getTransforms().add(rotate);
  }

  public void update(double endX, double endY) {
    double radius = Math.min(Math.abs(endX - startX), Math.abs(endY - startY)) / 2;
    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    circle.setCenterX(centerX);
    circle.setCenterY(centerY);
    circle.setRadius(radius);

    line1.setStartX(centerX);
    line1.setStartY(centerY - radius);
    line1.setEndX(centerX);
    line1.setEndY(centerY + radius);

    double angleOffset = Math.PI / 3 - Math.PI / 12;

    line2.setStartX(centerX - radius * Math.cos(angleOffset));
    line2.setStartY(centerY - radius * Math.sin(angleOffset));
    line2.setEndX(centerX + radius * Math.cos(angleOffset));
    line2.setEndY(centerY + radius * Math.sin(angleOffset));

    line3.setStartX(centerX - radius * Math.cos(angleOffset));
    line3.setStartY(centerY + radius * Math.sin(angleOffset));
    line3.setEndX(centerX + radius * Math.cos(angleOffset));
    line3.setEndY(centerY - radius * Math.sin(angleOffset));

    line1.setStroke(Color.BLACK);
    line2.setStroke(Color.BLACK);
    line3.setStroke(Color.BLACK);
  }

  @Override
  public void changeColor(Color color) {
    circle.setFill(color);
  }
}
