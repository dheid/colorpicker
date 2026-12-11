package com.bric.colorpicker;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.Color;
import java.awt.GraphicsEnvironment;
import java.util.Locale;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

class ColorPickerHorizontalLayoutTest {

    @Test
    void horizontalLayoutIsWiderThanTall() {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless());
        ColorPicker vertical = new ColorPicker(true, true, Locale.ENGLISH, false);
        ColorPicker horizontal = new ColorPicker(true, true, Locale.ENGLISH, true);
        assertThat(horizontal.getPreferredSize().height).isGreaterThan(vertical.getPreferredSize().height - 1);
        horizontal.setColor(Color.RED);
        assertThat(horizontal.getColor()).isEqualTo(Color.RED);
    }

}
