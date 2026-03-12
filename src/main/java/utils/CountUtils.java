package utils;

import org.openqa.selenium.WebDriver;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CountUtils {

    private static final String FILE_PATH = "src/test/resources/testdata/counter.txt";
    public static String incrementalID;

    private static int counter;
    static {
        // Load the counter from file on class initialization
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line = reader.readLine();
            if (line != null) {
                counter = Integer.parseInt(line);
            }
        } catch (IOException e) {
            counter = 0;    // If the file doesn't exist, we start from 0
        }
    }

    private static void saveCounter() {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(String.valueOf(counter));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void generateIncrementalID() {
        counter++;
        saveCounter(); // Save counter to the file
        incrementalID = String.valueOf(counter);
    }






}
