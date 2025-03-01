package com.example.cgproject;

import com.example.cgproject.ui.gradient.GradientPicker;
import com.example.cgproject.ui.gradient.LinearGradientPicker;
import com.example.cgproject.ui.gradient.RadialGradientPicker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class CGController {

  @FXML
  private MenuItem linearGradient, radialGradient;

  @FXML
  private VBox gradientPickerContainer;

  @FXML
  private Rectangle rectangle;

  @FXML
  private Button applyGradientBtn;

  private GradientPicker selectedGradientPicker;

  @FXML
  public void initialize() {
    linearGradient.setOnAction(this::handleLinearGradient);
    radialGradient.setOnAction(this::handleRadialGradient);
  }

  private void handleLinearGradient(ActionEvent event) {
    gradientPickerContainer.getChildren().clear();

    LinearGradientPicker picker = new LinearGradientPicker();
    gradientPickerContainer.getChildren().add(picker);
    gradientPickerContainer.getChildren().add(applyGradientBtn);

    gradientPickerContainer.setVisible(true);
    applyGradientBtn.setVisible(true);

    selectedGradientPicker = picker;
  }

  private void handleRadialGradient(ActionEvent event) {
    gradientPickerContainer.getChildren().clear();

    RadialGradientPicker picker = new RadialGradientPicker();
    gradientPickerContainer.getChildren().add(picker);
    gradientPickerContainer.getChildren().add(applyGradientBtn);

    gradientPickerContainer.setVisible(true);
    applyGradientBtn.setVisible(true);

    selectedGradientPicker = picker;
  }

  @FXML
  private void applyGradient(ActionEvent event) {
    if (selectedGradientPicker != null) {
      selectedGradientPicker.updateGradient(rectangle);
    } else {
      System.out.println("No gradient selected!");
    }
  }
}