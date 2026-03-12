package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementUtils;

public class Navbar {

    private ElementUtils element;
    private WebDriver driver;

    public Navbar (WebDriver driver) {
        this.driver = driver;
        this.element= new ElementUtils(driver);
    }


    //locators
    private By controlPanel = By.xpath("//span[text()='لوحة التحكم']");
    private By companiesProfile = By.xpath("//a[text()='ملف الشركات']");
    private By electronicServices = By.xpath("//a[text()='الخدمات الإلكترونية']");


    //webElements
    private WebElement controlPanelEle;
    private WebElement companiesProfileEle;
    private WebElement electronicServicesEle;


    //functions methods operations
    public void openControlPanel () {
        element.click(controlPanel);
    }

    public void openCompaniesProfile () {
        element.click(companiesProfile);
    }

    public void openElectronicServices () {
        element.click(electronicServices);
    }

    public void hoverOverElectronicServices() {
        element.hover(electronicServices);
    }




}
