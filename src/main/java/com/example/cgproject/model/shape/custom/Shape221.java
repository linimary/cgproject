package com.example.cgproject.model.shape.custom;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class Shape221 extends Group implements CustomShape {

  private final double startX;
  private final double startY;

  private final Rectangle rectangle;
  private final Line lineTopRightToCenter;
  private final Line lineBottomRightToCenter;
  private final Line lineCenterToLeftMid;

  public Shape221(double startX, double startY) {
    this.startX = startX;
    this.startY = startY;

    rectangle = new Rectangle();
    rectangle.setFill(Color.LIGHTBLUE);
    rectangle.setStroke(Color.BLACK);

    lineTopRightToCenter = new Line();
    lineBottomRightToCenter = new Line();
    lineCenterToLeftMid = new Line();

    lineTopRightToCenter.setStroke(Color.BLACK);
    lineBottomRightToCenter.setStroke(Color.BLACK);
    lineCenterToLeftMid.setStroke(Color.BLACK);

    getChildren().addAll(rectangle, lineTopRightToCenter, lineBottomRightToCenter,
        lineCenterToLeftMid);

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
    double midLeftX = x;
    double midLeftY = y + height / 2;

    lineTopRightToCenter.setStartX(x + width);
    lineTopRightToCenter.setStartY(y);
    lineTopRightToCenter.setEndX(centerX);
    lineTopRightToCenter.setEndY(centerY);

    lineBottomRightToCenter.setStartX(x + width);
    lineBottomRightToCenter.setStartY(y + height);
    lineBottomRightToCenter.setEndX(centerX);
    lineBottomRightToCenter.setEndY(centerY);

    lineCenterToLeftMid.setStartX(centerX);
    lineCenterToLeftMid.setStartY(centerY);
    lineCenterToLeftMid.setEndX(midLeftX);
    lineCenterToLeftMid.setEndY(midLeftY);
  }

  @Override
  public void changeColor(Color color) {
    rectangle.setFill(color);
  }
}

