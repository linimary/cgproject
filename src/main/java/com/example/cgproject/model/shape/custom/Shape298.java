package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape298 extends Group implements CustomShape {

  private final Polygon diamond = new Polygon();
  private final Line diagonalLine = new Line();
  private final Line verticalLine = new Line();

  private double width = 130;
  private double height = 100;

  public Shape298(double startX, double startY) {
    diamond.setFill(Color.LIGHTBLUE);
    diamond.setStroke(Color.BLACK);

    this.getChildren().addAll(diamond, diagonalLine, verticalLine);

    update(startX, startY, width, height);
  }

  public void update(double startX, double startY, double width, double height) {
    this.width = width;
    this.height = height;

    double halfWidth = width / 2;
    double halfHeight = height / 2;

    diamond.getPoints().setAll(
        startX, startY - halfHeight,
        startX + halfWidth, startY,
        startX, startY + halfHeight,
        startX - halfWidth, startY
    );

    diagonalLine.setStartX(startX - halfWidth);
    diagonalLine.setStartY(startY);
    diagonalLine.setEndX(startX + halfWidth);
    diagonalLine.setEndY(startY);

    verticalLine.setStartX(startX);
    verticalLine.setStartY(startY);
    verticalLine.setEndX(startX);
    verticalLine.setEndY(startY + halfHeight);
  }

  @Override
  public void changeColor(Color color) {
    diamond.setFill(color);
  }
}
