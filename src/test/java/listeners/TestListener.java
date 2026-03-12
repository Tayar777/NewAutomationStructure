package listeners;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;
import org.openqa.selenium.WebDriver;
import utils.AllureUtils;
import utils.CountUtils;
import utils.PropertyReader;
import utils.ScreenshotUtils;
import driver.DriverFactory;

public class TestListener implements ITestListener, IExecutionListener, IInvokedMethodListener {

    public void afterInvocation(IInvokedMethod method, ITestResult testResult){
        if (method.isTestMethod()){
            WebDriver driver = DriverFactory.getDriver();
            String testName = testResult.getName();
            ScreenshotUtils.captureScreenshot(driver, testName);
        }
    }

    public void onExecutionStart() {
        AllureUtils.cleanAllureResults();
        ScreenshotUtils.cleanScreenshotDirectory();
        PropertyReader.loadProperties();
        CountUtils.generateIncrementalID();
    }

    public void onExecutionFinish() {
        AllureUtils.generateAllureReport();
    }




}
