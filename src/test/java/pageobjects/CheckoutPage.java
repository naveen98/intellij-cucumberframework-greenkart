package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Webdriverwaitutils;

public class CheckoutPage
{
    public WebDriver driver;
    public Webdriverwaitutils wait;
    public CheckoutPage(WebDriver driver){
    this.driver=driver;

        PageFactory.initElements(driver,this);
        this.wait=new Webdriverwaitutils(driver);

    }
     @FindBy(css = "img[alt='Cart']")
     private WebElement cartbag;

    @FindBy(xpath = "//button[contains(text(),'PROCEED TO CHECKOUT')]")
    private WebElement checkoutbutton;

    @FindBy(css = ".promoBtn")
    private WebElement promobtn;

    @FindBy(xpath = "//button[contains(text(),'Place Order')]")
    private WebElement placeorder;

    public void checkoutitems() {
        try {
            WebElement cart = wait.waitForVisibility(cartbag);
            if (cart.isDisplayed())
                cart.click();

            WebElement checkout = wait.waitForVisibility(checkoutbutton);
            if (checkout.isDisplayed())
                checkout.click();

        } catch (Exception e) {
            throw new RuntimeException("Checkout flow failed", e);
        }
    }

        public boolean verifypromobtn(){

            return wait.waitForVisibility(promobtn).isDisplayed();

    }
    public boolean verifyplaceorder(){

        return wait.waitForVisibility(placeorder).isDisplayed();

    }



}
