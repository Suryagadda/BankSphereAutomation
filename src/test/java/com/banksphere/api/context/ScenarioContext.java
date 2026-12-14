
package com.banksphere.api.context;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private static final ThreadLocal<Map<String, Object>> context =
            ThreadLocal.withInitial(HashMap::new);

    // Store value
    public static void setValue(String key, Object value) {

        String variableName = key.replace("$", "");

        context.get().put(variableName, value);
    }

    // Retrieve value
    public static Object getValue(String key) {

        String variableName = key.replace("$", "");

        Object value = context.get().get(variableName);

        if (value == null) {

            throw new RuntimeException(
                    "No value found in ScenarioContext for: " + key);
        }

        return value;
    }

    // Clear scenario data
    public static void clear() {

        context.remove();
    }
}
