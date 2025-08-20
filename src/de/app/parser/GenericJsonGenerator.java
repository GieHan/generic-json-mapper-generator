package de.app.parser;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import de.app.parser.model.StandardizedData;

import java.io.FileReader;

@SuppressWarnings("unchecked") // Suppress warnings for legacy json-simple library
public class GenericJsonGenerator {

    /**
     * Generates a customer-specific JSON string from a StandardizedData object.
     *
     * @param data The standardized data to transform.
     * @param mapFilePath The path to the customer's mapping file.
     * @return A JSON formatted string.
     */
    public String generate(StandardizedData data, String mapFilePath) throws Exception {
        JSONParser parser = new JSONParser();

        // 1. Read the mapping configuration
        JSONObject mappingConfig = (JSONObject) parser.parse(new FileReader(mapFilePath));
        String idPath = (String) mappingConfig.get("id_path");
        String locationPath = (String) mappingConfig.get("location_path");

        // 2. Create the root of the output JSON
        JSONObject root = new JSONObject();

        // 3. Set the values in the JSON object using the paths
        setValueByPath(root, idPath, data.getId());
        setValueByPath(root, locationPath, data.getLocation());

        // 4. Return the final JSON string
        return root.toJSONString();
    }

    /**
     * Helper method to place a value into a nested JSONObject structure
     * based on a dot-notation path. It creates intermediate JSONObjects if they don't exist.
     *
     * @param root The root JSONObject to modify.
     * @param path The dot-notation path (e.g., "meta.geo.placement").
     * @param value The value to set at the final key.
     */
    private void setValueByPath(JSONObject root, String path, Object value) {
        String[] keys = path.split("\\.");
        JSONObject currentObject = root;

        // Navigate or create objects for all keys except the last one
        for (int i = 0; i < keys.length - 1; i++) {
            String key = keys[i];
            
            // If the next level object doesn't exist, create it
            if (!currentObject.containsKey(key)) {
                currentObject.put(key, new JSONObject());
            }
            
            // Move down to the next level
            currentObject = (JSONObject) currentObject.get(key);
        }

        // Set the final value on the final key
        currentObject.put(keys[keys.length - 1], value);
    }
}
