package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape0 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Polygon triangle = new Polygon();
  private final Line line1 = new Line();
  private final Line line2 = new Line();
  private final Line line3 = new Line();

  private double width = 120;
  private double height = 100;

  public Shape0(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    triangle.setFill(Color.LIGHTBLUE);
    triangle.setStroke(Color.BLACK);
    triangle.setStrokeWidth(1);

    this.getChildren().addAll(triangle, line1, line2, line3);

    update(startX, startY, width, height);
  }

  public void update(double startX, double startY, double width, double height) {
    this.width = width;
    this.height = height;

    double centerX = startX + width / 2;
    double centerY = startY + height / 2;

    triangle.getPoints().setAll(
        centerX, startY,
        startX, startY + height,
        startX + width, startY + height
    );

    line1.setStartX(centerX);
    line1.setStartY(centerY);
    line1.setEndX(startX);
    line1.setEndY(startY + height);

    line2.setStartX(centerX);
    line2.setStartY(centerY);
    line2.setEndX(startX + width);
    line2.setEndY(startY + height);

    line3.setStartX(centerX);
    line3.setStartY(centerY);
    line3.setEndX(centerX);
    line3.setEndY(startY);
  }

  public void setDimensions(double width, double height) {
    update(startX, startY, width, height);
  }

  @Override
  public void changeColor(Color color) {
    triangle.setFill(color);
  }
}