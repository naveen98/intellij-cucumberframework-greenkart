package pageobjects;

import org.openqa.selenium.WebDriver;
import utils.Webdriverwaitutils;

public class PageObjectManager {

    public LandingPage lp;
    public WebDriver driver;
    public OffersPage op;
    public CheckoutPage checkout;


    public PageObjectManager(WebDriver driver){
        this.driver=driver;


    }



    public LandingPage getlandingpage(){
        lp=new LandingPage(driver);
        return lp;

    }
    public OffersPage getOffersPage(){
        op=new OffersPage(driver);
        return op;

    }
    public CheckoutPage getcheckoutpage(){
      checkout=new CheckoutPage(driver);
      return checkout;
    }

}

