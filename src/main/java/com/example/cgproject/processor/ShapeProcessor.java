package com.example.cgproject.processor;

import com.example.cgproject.model.shape.Group;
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
  private double initialX, initialY;
  private double initialRotate;
  private boolean isSquare;
  private final List<Shape> shapes = new ArrayList<>();
  private final List<Shape> selectedShapes = new ArrayList<>();
  private Group currentGroup;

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

  public void handleShapeSelection(MouseEvent event, Pane canvas) {
    canvas.getChildren().stream().filter(Shape.class::isInstance).map(Shape.class::cast)
        .forEach(shape -> {
          double localX = event.getX() - shape.getLayoutX();
          double localY = event.getY() - shape.getLayoutY();
          boolean isSelected = shape.contains(localX, localY);
          shape.setStrokeWidth(isSelected ? 3 : 1);
          shape.setStroke(isSelected ? Color.RED : Color.BLACK);
          if (isSelected) {
            currentShape = shape;
            startX = event.getX();
            startY = event.getY();
            initialX = currentShape.getLayoutX();
            initialY = currentShape.getLayoutY();
          }
        });
  }

  public void handleRectangleSelection(MouseEvent event, Pane canvas) {
    Rectangle selectionRectangle = new Rectangle();
    selectionRectangle.setFill(Color.TRANSPARENT);
    selectionRectangle.setStroke(Color.BLUE);
    selectionRectangle.getStrokeDashArray().addAll(5.0, 5.0);
    canvas.getChildren().add(selectionRectangle);

    double startX = event.getX();
    double startY = event.getY();

    canvas.setOnMouseDragged(dragEvent -> {
      double endX = dragEvent.getX();
      double endY = dragEvent.getY();

      selectionRectangle.setX(Math.min(startX, endX));
      selectionRectangle.setY(Math.min(startY, endY));
      selectionRectangle.setWidth(Math.abs(endX - startX));
      selectionRectangle.setHeight(Math.abs(endY - startY));
    });

    canvas.setOnMouseReleased(releaseEvent -> {
      canvas.getChildren().remove(selectionRectangle);

      canvas.getChildren().stream().filter(Shape.class::isInstance).map(Shape.class::cast)
          .forEach(shape -> {
            if (selectionRectangle.getBoundsInParent().intersects(shape.getBoundsInParent())) {
              shape.setStrokeWidth(3);
              shape.setStroke(Color.RED);
              selectedShapes.add(shape);
            } else {
              shape.setStrokeWidth(1);
              shape.setStroke(Color.BLACK);
            }
          });

      canvas.setOnMouseDragged(null);
      canvas.setOnMouseReleased(null);
    });
  }

  public void startMoving(MouseEvent event) {
    if (currentShape != null) {
      startX = event.getX();
      startY = event.getY();
      initialX = currentShape.getLayoutX();
      initialY = currentShape.getLayoutY();
    }
  }

  public void updateMoving(MouseEvent event) {
    if (currentShape != null) {
      double deltaX = event.getX() - startX;
      double deltaY = event.getY() - startY;
      currentShape.setLayoutX(initialX + deltaX);
      currentShape.setLayoutY(initialY + deltaY);
    }
  }

  public void startRotating(MouseEvent event) {
    if (currentShape != null) {
      startX = event.getX();
      startY = event.getY();
      initialRotate = currentShape.getRotate();
    }
  }

  public void updateRotating(MouseEvent event) {
    if (currentShape != null) {
      double deltaX = event.getX() - startX;
      double deltaY = event.getY() - startY;
      double angle = Math.toDegrees(Math.atan2(deltaY, deltaX));
      currentShape.setRotate(initialRotate + angle);
    }
  }

  public void deleteCurrentShape(Pane canvas) {
    if (currentShape != null) {
      canvas.getChildren().remove(currentShape);
      shapes.remove(currentShape);
      currentShape = null;
    }
  }

  public Shape getCurrentShape() {
    return currentShape;
  }

  public void startGrouping() {
    selectedShapes.clear();
    currentGroup = new Group();
  }

  public void finalizeGroup() {
    if (currentGroup != null) {
      currentGroup = null;
    }
  }

  public void changeGroupColor(Color color) {
    for (Shape shape : selectedShapes) {
      shape.setFill(color);
    }
  }

  public void deleteGroupShapes(Pane canvas) {
    for (Shape shape : selectedShapes) {
      canvas.getChildren().remove(shape);
      shapes.remove(shape);
    }

    selectedShapes.clear();
  }

  public List<Shape> getSelectedShapes() {
    return selectedShapes;
  }

  public void applyColorToShapeType(ShapeType shapeType, Color color, Pane canvas) {
    for (var node : canvas.getChildren()) {
      if (node instanceof Shape shape) {
        if (shapeTypeMatches(shape, shapeType)) {
          shape.setFill(color);
        }
      }
    }
  }

  private boolean shapeTypeMatches(Shape shape, ShapeType shapeType) {
    return switch (shapeType) {
      case LINE -> shape instanceof Line;
      case RECTANGLE, SQUARE -> shape instanceof Rectangle;
      case TRIANGLE -> shape instanceof Triangle;
      case CIRCLE -> shape instanceof Circle;
      case ELLIPSE -> shape instanceof Ellipse;
      case STAR -> shape instanceof Star;
    };
  }
}
