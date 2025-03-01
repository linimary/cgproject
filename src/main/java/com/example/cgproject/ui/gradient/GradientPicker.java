package com.example.cgproject.ui.gradient;

import javafx.geometry.Insets;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Shape;

public abstract class GradientPicker extends VBox {

  protected ColorPicker startColorPicker;
  protected ColorPicker endColorPicker;

  public GradientPicker() {
    this.setSpacing(10);
    this.setPadding(new Insets(10));
  }

  public abstract Paint getGradient();

  public void updateGradient(Shape shape) {
    Paint gradient = getGradient();

    if (shape != null) {
      shape.setFill(gradient);
    }
  }
}
