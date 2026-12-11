package com.bric.colorpicker.colorslider;

import static org.assertj.core.api.Assertions.assertThat;

import com.bric.colorpicker.ColorPickerMode;
import com.bric.colorpicker.models.ColorModel;
import com.bric.colorpicker.models.ModeModel;
import java.awt.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ColorSliderTest {

    private final ColorModel colorModel = new ColorModel();
    private final ModeModel modeModel = new ModeModel();
    private final ColorSlider slider = new ColorSlider();

    @BeforeEach
    void setUp() {
        colorModel.addColorListener(slider);
        modeModel.addListener(slider);
        colorModel.setColor(Color.BLACK);
    }

    @Test
    void updatesValueOnColorChangeAfterModeChangeWithoutValueChange() {
        modeModel.setMode(ColorPickerMode.BRIGHTNESS);

        colorModel.setColor(Color.WHITE);

        assertThat(slider.getValue()).isEqualTo(100);
    }

    @Test
    void updatesValueOnEveryColorChange() {
        modeModel.setMode(ColorPickerMode.HUE);

        colorModel.setColor(Color.GREEN);
        assertThat(slider.getValue()).isEqualTo(120);

        colorModel.setColor(Color.BLUE);
        assertThat(slider.getValue()).isEqualTo(240);
    }

    @Test
    void updatesValueOnModeChange() {
        colorModel.setColor(Color.GREEN);
        modeModel.setMode(ColorPickerMode.RED);
        assertThat(slider.getValue()).isZero();

        modeModel.setMode(ColorPickerMode.GREEN);

        assertThat(slider.getValue()).isEqualTo(255);
    }

    @Test
    void modeChangeDoesNotFireChangeWhileUpdating() {
        colorModel.setColor(Color.RED);
        modeModel.setMode(ColorPickerMode.RED);
        boolean[] firedWhileNotUpdating = {false};
        slider.addChangeListener(e -> {
            if (!slider.isUpdating()) {
                firedWhileNotUpdating[0] = true;
            }
        });

        modeModel.setMode(ColorPickerMode.BRIGHTNESS);

        assertThat(slider.getValue()).isEqualTo(100);
        assertThat(firedWhileNotUpdating[0]).isFalse();
    }

}
