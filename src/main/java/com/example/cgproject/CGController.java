package com.example.cgproject;

import com.example.cgproject.model.shape.custom.Shape0;
import com.example.cgproject.model.shape.custom.Shape1;
import com.example.cgproject.model.shape.custom.Shape2;
import com.example.cgproject.model.shape.custom.Shape206;
import com.example.cgproject.model.shape.custom.Shape212;
import com.example.cgproject.model.shape.custom.Shape221;
import com.example.cgproject.model.shape.custom.Shape237;
import com.example.cgproject.model.shape.custom.Shape240;
import com.example.cgproject.model.shape.custom.Shape253;
import com.example.cgproject.model.shape.custom.Shape264;
import com.example.cgproject.model.shape.custom.Shape275;
import com.example.cgproject.model.shape.custom.Shape289;
import com.example.cgproject.model.shape.custom.Shape298;
import com.example.cgproject.model.shape.custom.Shape3;
import com.example.cgproject.model.shape.custom.Shape4;
import com.example.cgproject.model.shape.custom.Shape5;
import com.example.cgproject.model.shape.custom.Shape6;
import com.example.cgproject.model.shape.custom.Shape7;
import com.example.cgproject.model.shape.custom.Shape8;
import com.example.cgproject.model.shape.custom.Shape9;
import com.example.cgproject.model.shape.enums.ShapeType;
import com.example.cgproject.processor.CustomShapeProcessor;
import com.example.cgproject.processor.ImageProcessor;
import com.example.cgproject.processor.ShapeProcessor;
import com.example.cgproject.ui.gradient.GradientPicker;
import com.example.cgproject.ui.gradient.LinearGradientPicker;
import com.example.cgproject.ui.gradient.RadialGradientPicker;
import java.util.Optional;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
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
  private Pane canvas1, canvas2;

  @FXML
  private TabPane tabPane;

  @FXML
  private MenuButton shapesMenuButton;

  @FXML
  private MenuItem lineMenuItem, rectangleMenuItem, squareMenuItem, triangleMenuItem, circleMenuItem, ellipseMenuItem, starMenuItem;

  @FXML
  private Button customShapeButton;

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
  private ToggleButton groupTool;

  @FXML
  private ComboBox<ShapeType> shapeTypeComboBox;

  private Pane currentCanvas;
  private GradientPicker selectedGradientPicker;
  private ShapeType currentShapeType;
  private ShapeProcessor shapeProcessor;
  private ImageProcessor imageProcessor;
  private CustomShapeProcessor customShapeProcessor;
  private boolean isDrawingMode, isResizingMode, isSelectionMode, isMovingMode, isRotatingMode, isGroupingMode;

  @FXML
  public void initialize() {
    initializeMenuGraphics();
    initializeTabPaneListener();

    shapeProcessor = new ShapeProcessor();
    imageProcessor = new ImageProcessor();
    customShapeProcessor = new CustomShapeProcessor();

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
    isRotatingMode = false;
    isMovingMode = false;
    updateCursorStyle();
  }

  @FXML
  private void drawCustomShape() {
    var customShape = new Shape0(100, 100);
    Pane canvas = currentCanvas;

    customShapeProcessor.setContextMenu(customShape, canvas, colorPicker);
    canvas.getChildren().add(customShape);
  }

  @FXML
  private void onMousePressed(MouseEvent event) {
    if (isDrawingMode) {
      shapeProcessor.startDrawing(currentCanvas, event.getX(), event.getY(), currentShapeType);
    } else if (isSelectionMode) {
      shapeProcessor.handleShapeSelection(event, currentCanvas);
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
    isRotatingMode = false;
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
    isMovingMode = false;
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
      shapeProcessor.deleteGroupShapes(currentCanvas);
    } else {
      shapeProcessor.deleteCurrentShape(currentCanvas);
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
    shapeProcessor.applyColorToShapeType(currentShapeType, color, currentCanvas);
  }

  @FXML
  private void handleImportImage(ActionEvent event) {
    imageProcessor.chooseAndImportImage(currentCanvas);
  }

  @FXML
  private void handleExportImage(ActionEvent event) {
    imageProcessor.exportPaneToImage(currentCanvas);
  }

  private void initializeTabPaneListener() {
    tabPane.getSelectionModel().selectedItemProperty()
        .addListener((observable, oldTab, newTab) -> updateCurrentCanvas());
    updateCurrentCanvas();
  }

  private void updateCurrentCanvas() {
    Tab selectedTab = tabPane.getSelectionModel().getSelectedItem();
    if (selectedTab.getText().equals("Canvas 1")) {
      currentCanvas = canvas1;
    } else {
      currentCanvas = canvas2;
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

  private void handleGroupToolAction() {
    isGroupingMode = groupTool.isSelected();
    if (isGroupingMode) {
      currentCanvas.setOnMousePressed(
          mouseEvent -> shapeProcessor.handleRectangleSelection(mouseEvent, currentCanvas));
      shapeProcessor.startGrouping();
    } else {
      currentCanvas.setOnMousePressed(null);
      shapeProcessor.finalizeGroup();
      isGroupingMode = false;
    }
  }

  private void updateCursorStyle() {
    if (isDrawingMode) {
      currentCanvas.setCursor(Cursor.CROSSHAIR);
    } else if (isMovingMode) {
      currentCanvas.setCursor(Cursor.MOVE);
    } else if (isResizingMode) {
      currentCanvas.setCursor(Cursor.SE_RESIZE);
    } else if (isRotatingMode) {
      currentCanvas.setCursor(Cursor.OPEN_HAND);
    } else {
      currentCanvas.setCursor(Cursor.DEFAULT);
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

  @FXML
  private void handleAbout(ActionEvent event) {
    var alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("About");
    alert.setHeaderText("About This Application");
    alert.setContentText("This is a university project developed by Mary L.");
    alert.showAndWait();
  }

  @FXML
  private void handleCloseApp(ActionEvent event) {
    var alert = new Alert(AlertType.CONFIRMATION);
    alert.setTitle("Confirmation Dialog");
    alert.setHeaderText("Close Application");
    alert.setContentText("Are you sure you want to exit?");

    Optional<ButtonType> result = alert.showAndWait();
    if (result.isPresent() && result.get() == ButtonType.OK) {
      Platform.exit();
    }
  }
}