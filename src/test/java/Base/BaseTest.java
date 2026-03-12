package Base;

import driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.login.LoginPage;
import utils.ConfigReader;

import java.io.IOException;

public class BaseTest {

    protected WebDriver driver;


    //change the annotation from BeforeClass to BeforeMethod in the parallel execution case
    @BeforeClass
    public void setUp() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
    }

    //change the annotation from AfterClass to AfterMethod in the parallel execution case
    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
    }


}
