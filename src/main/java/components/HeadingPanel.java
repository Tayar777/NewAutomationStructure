package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementUtils;

public class HeadingPanel {

    private ElementUtils element;
    private WebDriver driver;

    public HeadingPanel (WebDriver driver) {
        this.driver = driver;
        this.element= new ElementUtils(driver);
    }


    //locators
    private By title = By.xpath("");
    private By startServiceBtn = By.xpath("//button[text()='ابدأ الخدمة']");
    private By createNewDraft = By.xpath("//h4[text()='إنشاء طلب جديد']");


    //webElements
    private WebElement titleEle;
    private WebElement startServiceBtnEle;
    private WebElement createNewDraftEle;


    //functions methods operations
    public void clickStartService() throws InterruptedException {
        element.click(startServiceBtn);
        try {
            element.click(createNewDraft);
        } catch (Exception e) {
        }
    }


    //assertions
    public boolean isPageTitleVisible () {
        try {
            element.isDisplayed(title);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }



}
