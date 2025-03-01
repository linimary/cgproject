package com.example.cgproject.ui.gradient;

import javafx.scene.control.ColorPicker;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Paint;
import javafx.scene.paint.Stop;

public class LinearGradientPicker extends GradientPicker {

  private Slider angleSlider;

  public LinearGradientPicker() {
    super();
    initUI();
  }

  private void initUI() {
    startColorPicker = new ColorPicker(Color.BLACK);
    endColorPicker = new ColorPicker(Color.WHITE);
    angleSlider = new Slider(0, 360, 0);

    this.getChildren().addAll(startColorPicker, endColorPicker, angleSlider);

    angleSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
      if (getShape() != null) {
        updateGradient(getShape());
      }
    });
  }

  @Override
  public Paint getGradient() {
    double angle = Math.toRadians(angleSlider.getValue());

    double x1 = 0.5 - Math.cos(angle) / 2;
    double y1 = 0.5 - Math.sin(angle) / 2;
    double x2 = 0.5 + Math.cos(angle) / 2;
    double y2 = 0.5 + Math.sin(angle) / 2;

    return new LinearGradient(x1, y1, x2, y2, true, CycleMethod.NO_CYCLE,
        new Stop(0, startColorPicker.getValue()),
        new Stop(1, endColorPicker.getValue()));
  }
}

