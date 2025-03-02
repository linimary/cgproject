package com.example.cgproject;

import com.example.cgproject.model.shape.enums.ShapeType;
import com.example.cgproject.processor.ShapeProcessor;
import com.example.cgproject.ui.gradient.GradientPicker;
import com.example.cgproject.ui.gradient.LinearGradientPicker;
import com.example.cgproject.ui.gradient.RadialGradientPicker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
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
  private ColorPicker colorPicker;

  @FXML
  private Button applyGradientBtn;

  @FXML
  private Pane canvas;

  private GradientPicker selectedGradientPicker;
  private ShapeType currentShapeType;
  private ShapeProcessor shapeProcessor;
  private boolean isDrawingMode;

  @FXML
  public void initialize() {
    shapeProcessor = new ShapeProcessor();

    initializeGradientHandlers();
    initializeColorPickerHandler();
  }

  @FXML
  private void setShapeType(ActionEvent event) {
    String text = ((MenuItem) event.getSource()).getText();
    currentShapeType = ShapeType.valueOf(text.toUpperCase());
    isDrawingMode = true;
  }

  @FXML
  private void onMousePressed(MouseEvent event) {
    if (!isDrawingMode) {
      return;
    }

    shapeProcessor.startDrawing(canvas, event.getX(), event.getY(), currentShapeType);
  }

  @FXML
  private void onMouseDragged(MouseEvent event) {
    shapeProcessor.updateShape(event);
  }

  @FXML
  public void onMouseReleased() {
    isDrawingMode = false;
  }

  @FXML
  private void changeShapeColor(ActionEvent event) {
    var shape = shapeProcessor.getCurrentShape();
    if (shape != null) {
      var color = colorPicker.getValue();
      shape.setFill(color);
    }
  }

  @FXML
  private void applyGradient(ActionEvent event) {
    var shape = shapeProcessor.getCurrentShape();

    if (selectedGradientPicker != null) {
      selectedGradientPicker.updateGradient(shape);
    }
  }

  private void initializeColorPickerHandler() {
    colorPicker.setOnShowing(event -> gradientPickerContainer.setVisible(false));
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