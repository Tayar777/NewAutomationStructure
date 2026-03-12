package pages.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementUtils;

public class LoginPage {

    private ElementUtils element;
    private WebDriver driver;

    public LoginPage (WebDriver driver) {
        this.driver = driver;
        this.element= new ElementUtils(driver);
    }

    //locators
    private By acceptCache = By.xpath("//button[text()='قبول']");
    private By loginForm = By.xpath("");
    private By username = By.id("userName");
    private By password = By.id("password");
    private By loginBtn = By.xpath("//button[text()='تسجيل الدخول']");


    //webElements
    private WebElement acceptCacheEle;
    private WebElement loginFormEle;
    private WebElement usernameEle;
    private WebElement passwordEle;
    private WebElement loginBtnEle;


    //functions methods operations
    public void acceptCache () {
        element.click(acceptCache);
    }

    public void openLoginForm () {
        element.click(loginForm);
    }

    public void enterUsername (String text) {
        element.type(username, text);
    }

    public void enterPassword (String text) {
        element.type(password,text);
    }

    public void addAttachment (String path) {
    }

    public void clickLogin () {
        element.click(loginBtn);
    }







}
