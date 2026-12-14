package com.banksphere.api.utils;

import java.io.InputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ApiUtils {

    public static String readJsonFile(String fileName) {

        String resourcePath = "testdata/" + fileName;

        try (InputStream input =
                     ApiUtils.class
                             .getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (input == null) {

                throw new RuntimeException(
                        "JSON file not found: " + resourcePath);
            }

            return new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to read JSON file: " + fileName, e);
        }
    }
}