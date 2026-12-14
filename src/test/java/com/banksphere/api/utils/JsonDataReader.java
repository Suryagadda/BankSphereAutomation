
package com.banksphere.api.utils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonDataReader {

    private static final ObjectMapper objectMapper =
            new ObjectMapper();

    // Read multiple test cases from JSON file

    public static List<Map<String, Object>> readTestCases(
            String fileName) {

        try {

            String jsonData =
                    ApiUtils.readJsonFile(fileName);

            return objectMapper.readValue(
                    jsonData,
                    new TypeReference<List<Map<String, Object>>>() {}
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to parse JSON test data: " + fileName,
                    e
            );
        }
    }


    // Convert Java object into JSON string

    public static String convertToJson(Object data) {

        try {

            return objectMapper.writeValueAsString(data);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to convert test data into JSON",
                    e
            );
        }
    }
}
