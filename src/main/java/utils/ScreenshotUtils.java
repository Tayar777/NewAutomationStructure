package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver, String testName) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String screenshotDir = "src/test/resources/test-output/screenshots/";
        String fileName = testName + "_" + timestamp + ".png";
        String fullPath = screenshotDir + fileName;
        try {
            Files.createDirectories(Paths.get(screenshotDir));
            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), Paths.get(fullPath));
            AllureUtils.attachScreenshotsToAllure(fileName,fullPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return fullPath;
    }

    public static void cleanScreenshotDirectory() {
        Path screenshotPath = Paths.get("src/test/resources/test-output/screenshots");
        try {
            if (Files.exists(screenshotPath)) {
                Files.walk(screenshotPath)
                        .sorted(Comparator.reverseOrder())
                        .map(Path::toFile)
                        .forEach(File::delete);
            }
            Files.createDirectories(screenshotPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
