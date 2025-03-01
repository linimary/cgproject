package com.example.cgproject.model.shape;

import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class Triangle extends Polygon {

  public Triangle(double startX, double startY) {
    this.getPoints().addAll(startX, startY, startX, startY, startX, startY);

    this.setFill(Color.TRANSPARENT);
    this.setStroke(Color.BLACK);
  }

  public void update(double endX, double endY) {
    double width = endX - getPoints().get(0);

    getPoints().setAll(
        getPoints().get(0), getPoints().get(1),
        endX, getPoints().get(1),
        getPoints().get(0) + width, endY
    );
  }
}
