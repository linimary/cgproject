package com.example.cgproject.processor;

import com.example.cgproject.ui.gradient.GradientPicker;
import com.example.cgproject.ui.gradient.LinearGradientPicker;
import com.example.cgproject.ui.gradient.RadialGradientPicker;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class GradientProcessor {
  private final VBox gradientPickerContainer;
  private final Button applyGradientBtn;
  private GradientPicker selectedGradientPicker;

  public GradientProcessor(VBox gradientPickerContainer, Button applyGradientBtn) {
    this.gradientPickerContainer = gradientPickerContainer;
    this.applyGradientBtn = applyGradientBtn;
  }

  public void handleGradient(ActionEvent event, GradientPicker picker) {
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

  public void applyGradient(ActionEvent event) {
//    if (selectedGradientPicker != null) {
//      selectedGradientPicker.updateGradient();
//    } else {
//      System.out.println("No gradient selected!");
//    }
  }
}