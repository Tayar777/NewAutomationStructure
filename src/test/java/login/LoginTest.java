package login;

import Base.BaseTest;
import components.HeadingPanel;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.login.LoginPage;
import utils.JsonReader;
import utils.PropertyReader;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private HeadingPanel headingPanel;
    private JSONObject testData;


    @BeforeMethod
    public void callTheDrivers() {
        loginPage = new LoginPage(driver);
        headingPanel = new HeadingPanel(driver);
    }

    @Test
    public void loginWithValidUser() {
        testData = JsonReader.getData("testdata/users.json", "validUser");
        loginPage.acceptCache();
        loginPage.openLoginForm();
        loginPage.enterUsername(testData.getString("email"));
        loginPage.enterPassword(testData.getString("password"));
        loginPage.addAttachment(PropertyReader.getProperty("testAttachmentPath"));
        loginPage.clickLogin();
        Assert.assertTrue(headingPanel.isPageTitleVisible(),"title is not visible");
    }


}
