package com.example.cgproject.model.shape;

import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class Star extends Polygon {

  private final double startX;
  private final double startY;
  private double centerX;
  private double centerY;
  private double radiusOuter;
  private double radiusInner;
  private final int points;

  public Star(double startX, double startY, double radiusOuter, double radiusInner, int points) {
    this.startX = startX;
    this.startY = startY;
    this.centerX = startX;
    this.centerY = startY;
    this.radiusOuter = radiusOuter;
    this.radiusInner = radiusInner;
    this.points = points;
    this.setFill(Color.TRANSPARENT);
    this.setStroke(Color.BLACK);
//    updateStar();
  }

  public void update(double endX, double endY) {
    double width = Math.abs(endX - startX);
    double height = Math.abs(endY - startY);

    this.centerX = (startX + endX) / 2;
    this.centerY = (startY + endY) / 2;

    this.radiusOuter = Math.max(width, height) / 2;
    this.radiusInner = this.radiusOuter / 2;

    updateStar();
  }

  public void updateStar() {
    getPoints().clear();
    double angleStep = Math.PI / points;

    for (int i = 0; i < 2 * points; i++) {
      double angle = i * angleStep;
      double radius = (i % 2 == 0) ? radiusOuter : radiusInner;
      double x = centerX + radius * Math.cos(angle);
      double y = centerY + radius * Math.sin(angle);
      getPoints().addAll(x, y);
    }
  }
}
