package utils;

import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class JsonReader {

    /*
    TestData
    1.Static
        1.1.database snapshot (restore): the data is already saved in the database, you have a snapshot of this data saved in a file that you can use it in your framework
            recommended if you have your own environment,or you ensure that the data is safe (best practice)
    2.Dynamic
        2.1.database queries: run queries in your code to create the data
        2.2.API endpoints: use restAssured to create the data using api endpoints
        2.3.UI: create new data ex. users in the UI level (bad)
     */

    /*
    Different approaches for reading data
    excel & csv (bad practice: high complexity - version control not supported)
    json: when i have a structured data (keys & values) for ex: several users --> usernames and passwords
    properties: when i have few data (keys & values) for ex: attachment path / URL path ....
     */


//    private static JSONObject testData;
//
//    static {
//        try {
//
//            InputStream is = JsonReader.class
//                    .getClassLoader()
//                    .getResourceAsStream("testdata/users.json");
//
//            String jsonText = new Scanner(is, StandardCharsets.UTF_8)
//                    .useDelimiter("\\A")
//                    .next();
//
//            testData = new JSONObject(jsonText);
//
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to load test data");
//        }
//    }
//
//    public static JSONObject getUser(String userType) {
//        return testData.getJSONObject(userType);
//    }

    private static final Map<String, JSONObject> jsonCache = new HashMap<>();

    public static JSONObject getJsonFile(String filePath) {

        if (jsonCache.containsKey(filePath)) {
            return jsonCache.get(filePath);
        }

        try {

            InputStream is = JsonReader.class
                    .getClassLoader()
                    .getResourceAsStream(filePath);

            if (is == null) {
                throw new RuntimeException("JSON file not found: " + filePath);
            }

            String jsonText = new Scanner(is, StandardCharsets.UTF_8)
                    .useDelimiter("\\A")
                    .next();

            JSONObject jsonObject = new JSONObject(jsonText);

            jsonCache.put(filePath, jsonObject);

            return jsonObject;

        } catch (Exception e) {
            throw new RuntimeException("Failed to load JSON file: " + filePath, e);
        }
    }

    public static JSONObject getData(String filePath, String key) {
        return getJsonFile(filePath).getJSONObject(key);
    }


}
