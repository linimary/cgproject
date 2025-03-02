package com.example.cgproject;

import com.example.cgproject.model.shape.enums.ShapeType;
import com.example.cgproject.processor.ImageProcessor;
import com.example.cgproject.processor.ShapeProcessor;
import com.example.cgproject.ui.gradient.GradientPicker;
import com.example.cgproject.ui.gradient.LinearGradientPicker;
import com.example.cgproject.ui.gradient.RadialGradientPicker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Shape;
import org.kordamp.ikonli.fontawesome5.FontAwesomeRegular;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class CGController {

  @FXML
  private MenuButton shapesMenuButton;

  @FXML
  private MenuItem lineMenuItem, rectangleMenuItem, squareMenuItem, triangleMenuItem, circleMenuItem, ellipseMenuItem, starMenuItem;

  @FXML
  private Button selectButton, moveButton, resizeButton, rotateButton, deleteButton;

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

  @FXML
  private ToggleButton groupTool;

  @FXML
  private ComboBox<ShapeType> shapeTypeComboBox;

  private GradientPicker selectedGradientPicker;
  private ShapeType currentShapeType;
  private ShapeProcessor shapeProcessor;
  private ImageProcessor imageProcessor;
  private boolean isDrawingMode;
  private boolean isResizingMode;
  private boolean isSelectionMode;
  private boolean isMovingMode;
  private boolean isRotatingMode;
  private boolean isGroupingMode;

  @FXML
  public void initialize() {
    initializeMenuGraphics();

    shapeProcessor = new ShapeProcessor();
    imageProcessor = new ImageProcessor();

    initializeGradientHandlers();
    initializeColorPickerHandler();

    groupTool.setOnAction(event -> handleGroupToolAction());

    shapeTypeComboBox.getItems().setAll(ShapeType.values());
    shapeTypeComboBox.setOnAction(this::handleShapeTypeSelection);
  }

  @FXML
  private void setShapeType(ActionEvent event) {
    String text = ((MenuItem) event.getSource()).getText();
    currentShapeType = ShapeType.valueOf(text.toUpperCase());
    isDrawingMode = true;
    isResizingMode = false;
  }

  @FXML
  private void onMousePressed(MouseEvent event) {
    if (isGroupingMode) {
      shapeProcessor.handleGroupShapeSelection(event);
    } else if (isDrawingMode) {
      shapeProcessor.startDrawing(canvas, event.getX(), event.getY(), currentShapeType);
    } else if (isSelectionMode) {
      shapeProcessor.handleShapeSelection(event, canvas);
    } else if (isMovingMode) {
      shapeProcessor.startMoving(event);
    } else if (isRotatingMode) {
      shapeProcessor.startRotating(event);
    }
  }

  @FXML
  private void onMouseDragged(MouseEvent event) {
    if (isDrawingMode || isResizingMode) {
      shapeProcessor.updateShape(event);
    } else if (isMovingMode) {
      shapeProcessor.updateMoving(event);
    } else if (isRotatingMode) {
      shapeProcessor.updateRotating(event);
    }
  }

  @FXML
  public void onMouseReleased() {
    isDrawingMode = false;
    isResizingMode = false;
  }

  @FXML
  private void enableSelectionMode(ActionEvent event) {
    isDrawingMode = false;
    isResizingMode = false;
    isSelectionMode = true;
    updateCursorStyle();
  }

  @FXML
  private void enableMovingMode(ActionEvent event) {
    isDrawingMode = false;
    isResizingMode = false;
    isSelectionMode = false;
    isMovingMode = true;
    updateCursorStyle();
  }

  @FXML
  private void enableResizingMode(ActionEvent event) {
    isResizingMode = true;
    isDrawingMode = false;
    updateCursorStyle();
  }

  @FXML
  private void enableRotatingMode(ActionEvent event) {
    isDrawingMode = false;
    isResizingMode = false;
    isSelectionMode = false;
    isMovingMode = false;
    isRotatingMode = true;
    updateCursorStyle();
  }

  @FXML
  private void deleteShape(ActionEvent event) {
    if (isGroupingMode) {
      shapeProcessor.deleteGroupShapes(canvas);
    } else {
      shapeProcessor.deleteCurrentShape(canvas);
    }
  }

  @FXML
  private void changeShapeColor(ActionEvent event) {
    if (isGroupingMode) {
      var color = colorPicker.getValue();
      shapeProcessor.changeGroupColor(color);
    } else {
      var shape = shapeProcessor.getCurrentShape();
      if (shape != null) {
        var color = colorPicker.getValue();
        shape.setFill(color);
      }
    }
  }

  @FXML
  private void applyGradient(ActionEvent event) {
    if (isGroupingMode) {
      for (Shape shape : shapeProcessor.getSelectedShapes()) {
        if (selectedGradientPicker != null) {
          selectedGradientPicker.updateGradient(shape);
        }
      }
    } else {
      var shape = shapeProcessor.getCurrentShape();
      if (selectedGradientPicker != null) {
        selectedGradientPicker.updateGradient(shape);
      }
    }
  }

  @FXML
  private void handleShapeTypeSelection(ActionEvent event) {
    currentShapeType = shapeTypeComboBox.getValue();
    isDrawingMode = true;
    isResizingMode = false;
  }

  @FXML
  private void applyColorToShapeType(ActionEvent event) {
    var color = colorPicker.getValue();
    shapeProcessor.applyColorToShapeType(currentShapeType, color, canvas);
  }

  @FXML
  private void handleImportImage(ActionEvent event) {
    imageProcessor.chooseAndImportImage(canvas);
  }

  @FXML
  private void handleExportImage(ActionEvent event) {
    imageProcessor.exportPaneToImage(canvas);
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

  private void handleGroupToolAction() {
    isGroupingMode = groupTool.isSelected();
    if (isGroupingMode) {
      shapeProcessor.startGrouping();
    } else {
      shapeProcessor.finalizeGroup();
    }
  }

  private void updateCursorStyle() {
    if (isDrawingMode) {
      canvas.setCursor(Cursor.CROSSHAIR);
    } else if (isMovingMode) {
      canvas.setCursor(Cursor.MOVE);
    } else if (isResizingMode) {
      canvas.setCursor(Cursor.SE_RESIZE);
    } else if (isRotatingMode) {
      canvas.setCursor(Cursor.OPEN_HAND);
    } else {
      canvas.setCursor(Cursor.DEFAULT);
    }
  }

  private void initializeMenuGraphics() {
    shapesMenuButton.setGraphic(new FontIcon(FontAwesomeSolid.SHAPES));
    lineMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.MINUS_SQUARE));
    rectangleMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.SQUARE));
    squareMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.SQUARE));
    triangleMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.CARET_SQUARE_UP));
    circleMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.CIRCLE));
    ellipseMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.DOT_CIRCLE));
    starMenuItem.setGraphic(new FontIcon(FontAwesomeRegular.STAR));

    selectButton.setGraphic(new FontIcon(FontAwesomeSolid.MOUSE_POINTER));
    moveButton.setGraphic(new FontIcon(FontAwesomeSolid.ARROWS_ALT));
    resizeButton.setGraphic(new FontIcon(FontAwesomeSolid.EXPAND_ARROWS_ALT));
    rotateButton.setGraphic(new FontIcon(FontAwesomeSolid.SYNC_ALT));
    deleteButton.setGraphic(new FontIcon(FontAwesomeSolid.TRASH));
    groupTool.setGraphic(new FontIcon(FontAwesomeSolid.OBJECT_GROUP));
  }
}