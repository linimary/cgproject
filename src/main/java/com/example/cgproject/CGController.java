package com.example.cgproject;

import static com.example.cgproject.model.shape.enums.ShapeType.CIRCLE;
import static com.example.cgproject.model.shape.enums.ShapeType.ELLIPSE;
import static com.example.cgproject.model.shape.enums.ShapeType.LINE;
import static com.example.cgproject.model.shape.enums.ShapeType.RECTANGLE;
import static com.example.cgproject.model.shape.enums.ShapeType.SQUARE;
import static com.example.cgproject.model.shape.enums.ShapeType.STAR;
import static com.example.cgproject.model.shape.enums.ShapeType.TRIANGLE;

import com.example.cgproject.model.shape.enums.ShapeType;
import com.example.cgproject.processor.ShapeProcessor;
import com.example.cgproject.ui.gradient.GradientPicker;
import com.example.cgproject.ui.gradient.LinearGradientPicker;
import com.example.cgproject.ui.gradient.RadialGradientPicker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class CGController {

  @FXML
  private MenuItem linearGradient, radialGradient;

  @FXML
  private VBox gradientPickerContainer;

  @FXML
  private Button applyGradientBtn;

  @FXML
  private Pane canvas;

  private GradientPicker selectedGradientPicker;
  private ShapeType currentShapeType;
  private ShapeProcessor shapeProcessor;

  @FXML
  public void initialize() {
    shapeProcessor = new ShapeProcessor();

    initializeGradientHandlers();
  }

  @FXML
  private void setLine() {
    currentShapeType = LINE;
    shapeProcessor.startDrawing(canvas, 0, 0, LINE);
  }

  @FXML
  private void setRectangle(ActionEvent event) {
    currentShapeType = RECTANGLE;
    shapeProcessor.startDrawing(canvas, 0, 0, RECTANGLE);
  }

  @FXML
  private void setSquare() {
    currentShapeType = SQUARE;
    shapeProcessor.startDrawing(canvas, 0, 0, SQUARE);
  }

  @FXML
  private void setTriangle() {
    currentShapeType = TRIANGLE;
    shapeProcessor.startDrawing(canvas, 0, 0, TRIANGLE);
  }

  @FXML
  private void setCircle(ActionEvent event) {
    currentShapeType = CIRCLE;
    shapeProcessor.startDrawing(canvas, 0, 0, CIRCLE);
  }

  @FXML
  private void setEllipse(ActionEvent event) {
    currentShapeType = ELLIPSE;
    shapeProcessor.startDrawing(canvas, 0, 0, ELLIPSE);
  }

  @FXML
  private void setStar(ActionEvent event) {
    currentShapeType = STAR;
    shapeProcessor.startDrawing(canvas, 0, 0, STAR);
  }

  @FXML
  private void onMousePressed(MouseEvent event) {
    shapeProcessor.startDrawing(canvas, event.getX(), event.getY(), currentShapeType);
  }

  @FXML
  private void onMouseDragged(MouseEvent event) {
    shapeProcessor.updateShape(event);
  }

  @FXML
  private void applyGradient(ActionEvent event) {
    var shape = shapeProcessor.getCurrentShape();

    if (selectedGradientPicker != null) {
      selectedGradientPicker.updateGradient(shape);
    }
  }

  private void initializeGradientHandlers() {
    linearGradient.setOnAction(this::handleLinearGradient);
    radialGradient.setOnAction(this::handleRadialGradient);
  }

  private void handleGradient(ActionEvent event, GradientPicker picker) {
    showGradientPicker(picker);
  }

  private void showGradientPicker(GradientPicker picker) {
    gradientPickerContainer.getChildren().clear();
    gradientPickerContainer.getChildren().addAll(picker, applyGradientBtn);
    gradientPickerContainer.setVisible(true);
    applyGradientBtn.setVisible(true);
    selectedGradientPicker = picker;
  }

  public void handleLinearGradient(ActionEvent event) {
    handleGradient(event, new LinearGradientPicker());
  }

  public void handleRadialGradient(ActionEvent event) {
    handleGradient(event, new RadialGradientPicker());
  }
}