package com.houarizegai.calculator.util;

import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.*;

class ColorUtilTest {

    @Test
    void testValidHexColor() {
        Color result = ColorUtil.hex2Color("FF5733");
        assertEquals(255, result.getRed());
        assertEquals(87, result.getGreen());
        assertEquals(51, result.getBlue());
    }

    @Test
    void testValidHexColorWithHashPrefix() {
        Color result = ColorUtil.hex2Color("#FF5733");
        assertEquals(255, result.getRed());
        assertEquals(87, result.getGreen());
        assertEquals(51, result.getBlue());
    }

    @Test
    void testBlackColor() {
        Color result = ColorUtil.hex2Color("000000");
        assertEquals(Color.BLACK, result);
    }

    @Test
    void testWhiteColor() {
        Color result = ColorUtil.hex2Color("FFFFFF");
        assertEquals(Color.WHITE, result);
    }

    @Test
    void testNullHexColor() {
        Color result = ColorUtil.hex2Color(null);
        assertEquals(Color.BLACK, result); // Default color
    }

    @Test
    void testEmptyHexColor() {
        Color result = ColorUtil.hex2Color("");
        assertEquals(Color.BLACK, result); // Default color
    }

    @Test
    void testInvalidHexLength() {
        Color result = ColorUtil.hex2Color("FFF");
        assertEquals(Color.BLACK, result); // Default color
    }

    @Test
    void testInvalidHexCharacters() {
        Color result = ColorUtil.hex2Color("GGGGGG");
        assertEquals(Color.BLACK, result); // Default color
    }

    @Test
    void testHexColorWithSpaces() {
        Color result = ColorUtil.hex2Color("  FF5733  ");
        assertEquals(255, result.getRed());
        assertEquals(87, result.getGreen());
        assertEquals(51, result.getBlue());
    }

    @Test
    void testHex2ColorWithCustomDefault() {
        Color customDefault = Color.RED;
        Color result = ColorUtil.hex2Color("INVALID", customDefault);
        assertEquals(customDefault, result);
    }

    @Test
    void testHex2ColorWithCustomDefaultValidInput() {
        Color customDefault = Color.RED;
        Color result = ColorUtil.hex2Color("0000FF", customDefault);
        assertEquals(0, result.getRed());
        assertEquals(0, result.getGreen());
        assertEquals(255, result.getBlue());
    }
}
