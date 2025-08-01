package com.bookStore;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyUtil {
    private static Properties properties = new Properties();

    static {
        try (InputStream input = PropertyUtil.class.getClassLoader().getResourceAsStream("endpoints.properties")) {
            if (input != null) {
                properties.load(input);
            } else {
                throw new RuntimeException("endpoints.properties file not found");
            }
        } catch (IOException ex) {
            throw new RuntimeException("Failed to load endpoints.properties", ex);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
