
package com.banksphere.config;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties =
            new Properties();

    static {

        try (InputStream input =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                        "config.properties file not found!"
                );
            }

            properties.load(input);

            System.out.println(
                    "Configuration loaded successfully"
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load configuration", e
            );
        }
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException(
                    "Missing configuration key: " + key
            );
        }

        return value.trim();
    }

    public static int getIntProperty(String key) {

        return Integer.parseInt(getProperty(key));
    }

    public static boolean getBooleanProperty(String key) {

        return Boolean.parseBoolean(getProperty(key));
    }
}
