package com.houarizegai.calculator.util;

import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ColorUtil {

    private static final Logger LOGGER = Logger.getLogger(ColorUtil.class.getName());
    private static final Color DEFAULT_COLOR = Color.BLACK;

    private ColorUtil() {
        throw new AssertionError("Constructor is not allowed");
    }

    /**
     * Converts a hexadecimal color string to a Color object.
     *
     * @param colorHex the hexadecimal color string (e.g., "FF5733")
     * @return the corresponding Color object, or a default color (black) if conversion fails
     */
    public static Color hex2Color(String colorHex) {
        if (colorHex == null || colorHex.trim().isEmpty()) {
            LOGGER.log(Level.WARNING, "Null or empty color hex value provided, using default color");
            return DEFAULT_COLOR;
        }

        // Remove '#' prefix if present
        String hex = colorHex.trim().startsWith("#") ? colorHex.trim().substring(1) : colorHex.trim();

        if (hex.length() != 6) {
            LOGGER.log(Level.WARNING, "Invalid color hex length: {0}, expected 6 characters, using default color", hex);
            return DEFAULT_COLOR;
        }

        try {
            int r = Integer.valueOf(hex.substring(0, 2), 16);
            int g = Integer.valueOf(hex.substring(2, 4), 16);
            int b = Integer.valueOf(hex.substring(4, 6), 16);
            return new Color(r, g, b);
        } catch (NumberFormatException e) {
            LOGGER.log(Level.WARNING, "Failed to parse color hex: " + hex + ", using default color", e);
            return DEFAULT_COLOR;
        }
    }

    /**
     * Converts a hexadecimal color string to a Color object with a custom default.
     *
     * @param colorHex     the hexadecimal color string
     * @param defaultColor the color to return if conversion fails
     * @return the corresponding Color object, or the default color if conversion fails
     */
    public static Color hex2Color(String colorHex, Color defaultColor) {
        Color result = hex2Color(colorHex);
        return result.equals(DEFAULT_COLOR) ? defaultColor : result;
    }
}
