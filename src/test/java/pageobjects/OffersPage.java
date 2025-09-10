package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Webdriverwaitutils;

public class OffersPage {
    public WebDriver driver;
    public Webdriverwaitutils wait;

    public OffersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Webdriverwaitutils(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@type='search']")
    private WebElement search;

    @FindBy(xpath = "//tr/td[1]")
    private WebElement productname;

    public void searchtext(String name) {
      WebElement sear= wait.waitForVisibility(search);
      if(sear!=null&&sear.isDisplayed())
        wait.waitForEnterText(search, name);
    }

    public String getsearchtext() {
        wait.waitForVisibility(search);

        return wait.waitForVisibility(search).getAttribute("value");
    }

    public String getproducrtname() {
        wait.waitForVisibility(productname);

        return wait.waitForVisibility(productname).getText();
    }
}
