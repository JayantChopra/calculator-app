package com.houarizegai.calculator.theme;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.houarizegai.calculator.theme.properties.Theme;
import com.houarizegai.calculator.theme.properties.ThemeList;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ThemeLoader {

    private static final Logger LOGGER = Logger.getLogger(ThemeLoader.class.getName());
    private static final String THEME_CONFIG_PATH = "application.yaml";

    private ThemeLoader() {
        throw new AssertionError("Constructor is not allowed");
    }

    public static Map<String, Theme> loadThemes() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.findAndRegisterModules();

        try (InputStream inputStream = ThemeLoader.class.getClassLoader().getResourceAsStream(THEME_CONFIG_PATH)) {
            if (inputStream == null) {
                LOGGER.log(Level.SEVERE, "Theme configuration file not found: {0}", THEME_CONFIG_PATH);
                return Collections.emptyMap();
            }

            ThemeList themeList = mapper.readValue(inputStream, ThemeList.class);
            LOGGER.log(Level.INFO, "Successfully loaded {0} theme(s)", themeList.getThemesAsMap().size());
            return themeList.getThemesAsMap();
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to load themes from configuration file", e);
            return Collections.emptyMap();
        }
    }
}
