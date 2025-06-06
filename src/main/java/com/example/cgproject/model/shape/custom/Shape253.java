package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.transform.Rotate;

public class Shape253 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Circle circle;
  private final Line diagonalLine1;
  private final Line diagonalLine2;

  public Shape253(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    circle = new Circle();
    circle.setFill(Color.LIGHTBLUE);
    circle.setStroke(Color.BLACK);

    diagonalLine1 = new Line();
    diagonalLine2 = new Line();

    getChildren().addAll(circle, diagonalLine1, diagonalLine2);

    update(startX + 100, startY + 100);

    double centerX = (startX + startX + 100) / 2;
    double centerY = (startY + startY + 100) / 2;
    Rotate rotate = new Rotate(320, centerX, centerY);
    getTransforms().add(rotate);
  }

  public void update(double endX, double endY) {
    double radius = Math.min(Math.abs(endX - startX), Math.abs(endY - startY)) / 2;
    double centerX = (startX + endX) / 2;
    double centerY = (startY + endY) / 2;

    circle.setCenterX(centerX);
    circle.setCenterY(centerY);
    circle.setRadius(radius);

    double angle = Math.PI / 8;
    double lineOffset = radius * 0.90;
    double lineSpacing = radius * 0.4;

    diagonalLine1.setStartX(centerX - lineOffset * Math.cos(angle) + lineSpacing * Math.sin(angle));
    diagonalLine1.setStartY(centerY - lineOffset * Math.sin(angle) - lineSpacing * Math.cos(angle));
    diagonalLine1.setEndX(centerX + lineOffset * Math.cos(angle) + lineSpacing * Math.sin(angle));
    diagonalLine1.setEndY(centerY + lineOffset * Math.sin(angle) - lineSpacing * Math.cos(angle));

    diagonalLine2.setStartX(centerX - lineOffset * Math.cos(angle) - lineSpacing * Math.sin(angle));
    diagonalLine2.setStartY(centerY - lineOffset * Math.sin(angle) + lineSpacing * Math.cos(angle));
    diagonalLine2.setEndX(centerX + lineOffset * Math.cos(angle) - lineSpacing * Math.sin(angle));
    diagonalLine2.setEndY(centerY + lineOffset * Math.sin(angle) + lineSpacing * Math.cos(angle));
  }

  @Override
  public void changeColor(Color color) {
    circle.setFill(color);
  }
}