package com.example.cgproject.ui.gradient;

import javafx.scene.control.ColorPicker;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Paint;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;

public class RadialGradientPicker extends GradientPicker {

  private Slider radiusSlider;

  public RadialGradientPicker() {
    super();
    initUI();
  }

  private void initUI() {
    startColorPicker = new ColorPicker(Color.RED);
    endColorPicker = new ColorPicker(Color.BLUE);
    radiusSlider = new Slider(0, 100, 50);

    getChildren().addAll(startColorPicker, endColorPicker, radiusSlider);

    radiusSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
      if (getShape() != null) {
        updateGradient(getShape());
      }
    });
  }

  @Override
  public Paint getGradient() {
    return new RadialGradient(
        0, 0, 0.5, 0.5, radiusSlider.getValue() / 100, true, CycleMethod.NO_CYCLE,
        new Stop(0, startColorPicker.getValue()),
        new Stop(1, endColorPicker.getValue())
    );
  }
}

