package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class ElementUtils {

    private WebDriver driver;
    private WaitUtils wait;

    public ElementUtils (WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    private By dropdownItems = By.xpath("");
    private List<WebElement> dropdownItemsEle;



    public void type(By locator, String text) {
        WebElement element = wait.waitForClickable(locator);
        element.clear();
        element.sendKeys(text);
        System.out.println(text);
    }

    public void addAttachment(By attField,By inputLocator, String text) {
        wait.waitForVisible(attField);
        WebElement element = driver.findElement(inputLocator);
        element.sendKeys(text);
    }

    public void click(By locator) {
        WebElement element = wait.waitForClickable(locator);
        element.click();
    }

    public void selectDropdown(int index) {
        dropdownItemsEle = wait.waitForVisibleDropdown(dropdownItems);
        System.out.println(dropdownItemsEle.get(index).getText());
        dropdownItemsEle.get(index).click();
    }

    public void hover(By locator)  {
        WebElement element = wait.waitForVisible(locator);
        Actions hover = new Actions(driver);
        hover.moveToElement(element).perform();
    }

    public void isDisplayed(By locator) {
        WebElement element = wait.waitForVisible(locator);
        element.isDisplayed();
    }

    public void scrollToElement(By locator) {
        WebElement element = wait.waitForVisible(locator);
        Actions scroll = new Actions(driver);
        scroll.scrollToElement(element).scrollByAmount(0,200).build().perform();
    }

    public boolean isFieldFilled(By locator) {
        WebElement element = driver.findElement(locator);
        String value = element.getAttribute("value");
        return value != null && !value.trim().isEmpty();
    }

    public boolean areFieldsFilled(By... locators) {
        for (By locator : locators) {
            if (!isFieldFilled(locator)) {
                return false;
            }
        }
        return true;
    }





}
