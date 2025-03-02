package com.example.cgproject.processor;

import com.example.cgproject.model.shape.Star;
import com.example.cgproject.model.shape.Triangle;
import com.example.cgproject.model.shape.enums.ShapeType;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

public class ShapeProcessor {

  private Shape currentShape;
  private double startX, startY;
  private boolean isSquare;
  private List<Shape> shapes = new ArrayList<>();

  public void startDrawing(Pane canvas, double x, double y, ShapeType shapeType) {
    startX = x;
    startY = y;

    currentShape = createShape(shapeType, startX, startY);

    currentShape.setFill(Color.TRANSPARENT);
    currentShape.setStroke(Color.BLACK);
    canvas.getChildren().add(currentShape);
    shapes.add(currentShape);

    canvas.setOnMouseClicked(event -> handleShapeSelection(event, canvas));
  }

  private Shape createShape(ShapeType shapeType, double startX, double startY) {
    Shape shape;

    switch (shapeType) {
      case LINE:
        shape = new Line(startX, startY, startX, startY);
        break;
      case RECTANGLE:
        shape = new Rectangle(startX, startY, 0, 0);
        isSquare = false;
        break;
      case SQUARE:
        shape = new Rectangle(startX, startY, 0, 0);
        isSquare = true;
        break;
      case TRIANGLE:
        shape = new Triangle(startX, startY);
        break;
      case CIRCLE:
        shape = new Circle(startX, startY, 0);
        break;
      case ELLIPSE:
        shape = new Ellipse(startX, startY, 0, 0);
        break;
      case STAR:
        shape = new Star(startX, startY, 50, 25, 5);
        break;
      default:
        throw new IllegalArgumentException("Unsupported shape type");
    }

    return shape;
  }

  public void updateShape(MouseEvent event) {
    if (currentShape instanceof Line) {
      updateLine(event);
    } else if (currentShape instanceof Rectangle) {
      updateRectangle(event);
    } else if (currentShape instanceof Circle) {
      updateCircle(event);
    } else if (currentShape instanceof Ellipse) {
      updateEllipse(event);
    } else if (currentShape instanceof Triangle) {
      ((Triangle) currentShape).update(event.getX(), event.getY());
    } else if (currentShape instanceof Star) {
      ((Star) currentShape).update(event.getX(), event.getY());
    }
  }

  private void updateLine(MouseEvent event) {
    ((Line) currentShape).setEndX(event.getX());
    ((Line) currentShape).setEndY(event.getY());
  }

  private void updateRectangle(MouseEvent event) {
    double width = event.getX() - startX;
    double height = event.getY() - startY;

    if (isSquare) {
      double size = Math.max(Math.abs(width), Math.abs(height));
      ((Rectangle) currentShape).setWidth(size);
      ((Rectangle) currentShape).setHeight(size);
    } else {
      ((Rectangle) currentShape).setWidth(width);
      ((Rectangle) currentShape).setHeight(height);
    }
  }

  private void updateCircle(MouseEvent event) {
    double radius = Math.sqrt(
        Math.pow(event.getX() - startX, 2) + Math.pow(event.getY() - startY, 2));
    ((Circle) currentShape).setRadius(radius);
  }

  private void updateEllipse(MouseEvent event) {
    double radiusX = Math.abs(event.getX() - startX);
    double radiusY = Math.abs(event.getY() - startY);
    ((Ellipse) currentShape).setRadiusX(radiusX);
    ((Ellipse) currentShape).setRadiusY(radiusY);
  }

  private void handleShapeSelection(MouseEvent event, Pane canvas) {
    canvas.getChildren().stream()
        .filter(Shape.class::isInstance)
        .map(Shape.class::cast)
        .forEach(shape -> {
          boolean isSelected = shape.contains(event.getX(), event.getY());
          shape.setStrokeWidth(isSelected ? 3 : 1);
          shape.setStroke(isSelected ? Color.RED : Color.BLACK);
          if (isSelected) {
            currentShape = shape;
            System.out.println("current selected shape: " + currentShape);
          }
        });
  }

  public Shape getCurrentShape() {
    return currentShape;
  }

  public List<Shape> getCurrentShapes() {
    return shapes;
  }
}
