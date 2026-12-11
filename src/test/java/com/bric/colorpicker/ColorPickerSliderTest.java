package com.bric.colorpicker;

import static org.assertj.core.api.Assertions.assertThat;

import com.bric.colorpicker.colorslider.ColorSlider;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GraphicsEnvironment;
import java.util.Locale;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ColorPickerSliderTest {

    private ColorPicker colorPicker;
    private ColorSlider slider;

    @BeforeEach
    void setUp() {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless());
        colorPicker = new ColorPicker(true, false, Locale.ENGLISH);
        slider = findSlider(colorPicker);
    }

    @Test
    void setColorUpdatesSlider() {
        colorPicker.setColor(new Color(128, 0, 0));

        assertThat(slider.getValue()).isEqualTo(50);
    }

    @Test
    void setModeKeepsColor() {
        Color color = new Color(12, 34, 56);
        colorPicker.setColor(color);

        for (ColorPickerMode mode : new ColorPickerMode[]{ColorPickerMode.HUE, ColorPickerMode.SATURATION, ColorPickerMode.BRIGHTNESS,
            ColorPickerMode.RED, ColorPickerMode.GREEN, ColorPickerMode.BLUE}) {
            colorPicker.setMode(mode);
            assertThat(colorPicker.getColor()).isEqualTo(color);
        }
    }

    @ParameterizedTest
    @CsvSource({
        "HUE, 120, 0, 255, 0",
        "SATURATION, 0, 255, 255, 255",
        "BRIGHTNESS, 0, 0, 0, 0",
        "RED, 10, 10, 0, 0",
        "GREEN, 20, 255, 20, 0",
        "BLUE, 30, 255, 0, 30"
    })
    void movingSliderChangesColor(ColorPickerMode mode, int value, int red, int green, int blue) {
        colorPicker.setColor(Color.RED);
        colorPicker.setMode(mode);

        slider.setValue(value);

        assertThat(colorPicker.getColor()).isEqualTo(new Color(red, green, blue));
    }

    private static ColorSlider findSlider(Container container) {
        for (Component component : container.getComponents()) {
            if (component instanceof ColorSlider) {
                return (ColorSlider) component;
            }
            if (component instanceof Container) {
                ColorSlider slider = findSlider((Container) component);
                if (slider != null) {
                    return slider;
                }
            }
        }
        return null;
    }

}
