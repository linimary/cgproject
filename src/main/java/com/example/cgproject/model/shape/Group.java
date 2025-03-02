package com.example.cgproject.model.shape;

import javafx.scene.shape.Shape;
import java.util.ArrayList;
import java.util.List;

public class Group {

  private final List<Shape> shapes = new ArrayList<>();

  public void addShape(Shape shape) {
    shapes.add(shape);
  }

  public void removeShape(Shape shape) {
    shapes.remove(shape);
  }

  public List<Shape> getShapes() {
    return shapes;
  }

  public void move(double deltaX, double deltaY) {
    for (Shape shape : shapes) {
      shape.setLayoutX(shape.getLayoutX() + deltaX);
      shape.setLayoutY(shape.getLayoutY() + deltaY);
    }
  }

  public void rotate(double angle) {
    for (Shape shape : shapes) {
      shape.setRotate(shape.getRotate() + angle);
    }
  }

  public void scale(double scaleFactor) {
    for (Shape shape : shapes) {
      shape.setScaleX(shape.getScaleX() * scaleFactor);
      shape.setScaleY(shape.getScaleY() * scaleFactor);
    }
  }
}
