package com.banksphere.api.config;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ApiConfigReader {

    private static final Properties properties = new Properties();

    static {

        try (InputStream input =
                     ApiConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream("api-endpoints.properties")) {

            if (input == null) {
                throw new RuntimeException(
                        "api-endpoints.properties file not found");
            }

            properties.load(input);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load API endpoint properties", e);
        }
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {

            throw new RuntimeException(
                    "API configuration not found for key: " + key);
        }

        return value.trim();
    }
}