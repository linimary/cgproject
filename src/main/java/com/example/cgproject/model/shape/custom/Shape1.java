package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class Shape1 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Rectangle rectangle;
  private final Line lineTopLeftToCenter;
  private final Line lineBottomLeftToCenter;
  private final Line lineCenterToRightMid;

  public Shape1(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    rectangle = new Rectangle();
    rectangle.setFill(Color.LIGHTBLUE);
    rectangle.setStroke(Color.BLACK);

    lineTopLeftToCenter = new Line();
    lineBottomLeftToCenter = new Line();
    lineCenterToRightMid = new Line();

    lineTopLeftToCenter.setStroke(Color.BLACK);
    lineBottomLeftToCenter.setStroke(Color.BLACK);
    lineCenterToRightMid.setStroke(Color.BLACK);

    getChildren().addAll(rectangle, lineTopLeftToCenter, lineBottomLeftToCenter,
        lineCenterToRightMid);

    update(startX + 120, startY + 80);
  }

  public void update(double endX, double endY) {
    double x = Math.min(startX, endX);
    double y = Math.min(startY, endY);
    double width = Math.abs(endX - startX);
    double height = Math.abs(endY - startY);

    rectangle.setX(x);
    rectangle.setY(y);
    rectangle.setWidth(width);
    rectangle.setHeight(height);

    double centerX = x + width / 2;
    double centerY = y + height / 2;
    double midRightX = x + width;
    double midRightY = y + height / 2;

    lineTopLeftToCenter.setStartX(x);
    lineTopLeftToCenter.setStartY(y);
    lineTopLeftToCenter.setEndX(centerX);
    lineTopLeftToCenter.setEndY(centerY);

    lineBottomLeftToCenter.setStartX(x);
    lineBottomLeftToCenter.setStartY(y + height);
    lineBottomLeftToCenter.setEndX(centerX);
    lineBottomLeftToCenter.setEndY(centerY);

    lineCenterToRightMid.setStartX(centerX);
    lineCenterToRightMid.setStartY(centerY);
    lineCenterToRightMid.setEndX(midRightX);
    lineCenterToRightMid.setEndY(midRightY);
  }

  @Override
  public void changeColor(Color color) {
    rectangle.setFill(color);
  }
}

