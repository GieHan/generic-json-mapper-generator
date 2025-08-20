package de.app.parser;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import de.app.parser.model.StandardizedData;

import java.io.FileReader;

public class GenericParser {

    public StandardizedData parse(String dataFilePath, String mapFilePath) throws Exception {
        JSONParser parser = new JSONParser();

        // 1. Read the mapping configuration
        JSONObject mappingConfig = (JSONObject) parser.parse(new FileReader(mapFilePath));
        String idPath = (String) mappingConfig.get("id_path");
        String locationPath = (String) mappingConfig.get("location_path");

        // 2. Read the customer's data
        JSONObject customerData = (JSONObject) parser.parse(new FileReader(dataFilePath));

        // 3. Extract data using the paths from the mapping config
        String id = getValueFromPath(customerData, idPath);
        String location = getValueFromPath(customerData, locationPath);

        // 4. Populate your standardized object
        StandardizedData standardizedData = new StandardizedData();
        standardizedData.setId(id);
        standardizedData.setLocation(location);

        return standardizedData;
    }

    /**
     * A helper method to navigate the JSON object using a dot-notation path.
     */
    private String getValueFromPath(JSONObject jsonObject, String path) {
        String[] keys = path.split("\\.");
        JSONObject currentObject = jsonObject;
        for (int i = 0; i < keys.length - 1; i++) {
            if (currentObject.get(keys[i]) instanceof JSONObject) {
                currentObject = (JSONObject) currentObject.get(keys[i]);
            } else {
                return null; // Path is invalid
            }
        }
        return (String) currentObject.get(keys[keys.length - 1]);
    }
}