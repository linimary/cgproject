package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape6 extends Group {

  public Shape6(double startX, double startY) {
    Polygon trapezoid = new Polygon();
    trapezoid.getPoints().addAll(
        startX, startY,
        startX + 100, startY,
        startX + 120, startY + 60,
        startX - 20, startY + 60
    );
    trapezoid.setFill(Color.LIGHTBLUE);
    trapezoid.setStroke(Color.BLACK);

    double centerX = (startX + (startX + 100) + (startX + 120) + (startX - 20)) / 4;
    double centerY = (startY + startY + (startY + 60) + (startY + 60)) / 4;

    double rightMiddleX = (startX + 100 + startX + 120) / 2;
    double rightMiddleY = (startY + startY + 60) / 2;

    Line line1 = new Line(startX, startY, centerX, centerY);
    Line line2 = new Line(centerX, centerY, rightMiddleX, rightMiddleY);
    Line line3 = new Line(centerX, centerY, (startX + 50), (startY + 60));

    this.getChildren().addAll(trapezoid, line1, line2, line3);
  }
}