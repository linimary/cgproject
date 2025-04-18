package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;

public class Shape8 extends Group {

  public Shape8(double startX, double startY) {
    Polygon diamond = new Polygon();
    diamond.getPoints().addAll(
        startX, startY - 50,
        startX + 50, startY,
        startX, startY + 50,
        startX - 50, startY
    );
    diamond.setFill(Color.LIGHTBLUE);
    diamond.setStroke(Color.BLACK);

    Line diagonalLine = new Line(startX - 50, startY, startX + 50, startY);
    Line verticalLine = new Line(startX, startY, startX, startY + 50);

    this.getChildren().addAll(diamond, diagonalLine, verticalLine);
  }
}
