package pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Webdriverwaitutils;

public class LandingPage {
    public WebDriver driver;
    public Webdriverwaitutils wait;
    public JavascriptExecutor js;


    public LandingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Webdriverwaitutils(driver);
        this.js=(JavascriptExecutor)driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@type='search']")
    private WebElement search;

    @FindBy(xpath = "//h4[text()='Tomato - 1 Kg']")
    private WebElement productname;

    @FindBy(linkText = "Top Deals")
    private WebElement topdeals;

    @FindBy(css="a.increment")private WebElement incrementquant;
    @FindBy(css=".product-action button")private WebElement addtocart;


    public void incrementQuantity(int quantity) {
        try {
            int i = quantity - 1;
            while (i > 0) {
                WebElement quan = wait.waitForVisibility(incrementquant);
                if (quan != null && quan.isDisplayed()) {
                    try {
                        quan.click();  // normal click
                    } catch (Exception clickEx) {
                        // fallback to JS click
                        JavascriptExecutor js = (JavascriptExecutor) driver;
                        js.executeScript("arguments[0].click();", quan);
                    }
                }
                i--;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

public void addtocarts(){
        try {
            WebElement cart = wait.waitForVisibility(addtocart);
            if (cart.isDisplayed())
                wait.waitForVisibility(addtocart).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", addtocart);        }

}

    public void searchtext(String name) {

        try {
            wait.waitForVisibility(search);
        wait.waitForEnterText(search, name);
    } catch(Exception e)
    {
        System.out.println("search not found " + e.getMessage());
    }
}

    public String getsearchtext(){

             wait.waitForVisibility(search);


            return wait.waitForVisibility(search).getAttribute("value");

    }

    public String getproducrtname() {

        wait.waitForVisibility(productname);

        return wait.waitForVisibility(productname).getText();
    }

    public void selecttopdeals(){
        try {
            WebElement topd = wait.waitForVisibility(topdeals);
            if (topd.isDisplayed()) {

                wait.waitForVisibility(topdeals).click();
            }
        }

        catch(Exception e)
            {
                System.out.println("select top deals not clicked" + e.getMessage());
            }
    }

    public String getTitleLandingPage()
    {
        return driver.getTitle();
    }

}
