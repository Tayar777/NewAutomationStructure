package utils;

import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;

import static java.nio.file.Files.newInputStream;

public class AllureUtils {

    //this to delete the previous report json files and overwrite the new one
    public static void cleanAllureResults(){
        FileUtils.deleteQuietly(new File("allure-results"));
    }

    // it deletes the old report html and generate a new one
    public static void generateAllureReport() {

        try {
            ProcessBuilder builder = new ProcessBuilder(
                    "cmd.exe", "/c",
                    "rmdir /s /q allure-report & allure generate -o allure-report"
            );

            builder.inheritIO();
            Process process = builder.start();
            process.waitFor();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

        public static void attachScreenshotsToAllure(String screenshotName, String screenshotPath){
            try (FileInputStream fis = new FileInputStream(Path.of(screenshotPath).toFile())) {
                Allure.addAttachment(
                        screenshotName,      // Name displayed in report
                        "image/png",         // MIME type
                        fis,                 // InputStream of the file
                        ".png"               // File extension
                );
            } catch (IOException e) {
                e.printStackTrace();
            }
        }




}
