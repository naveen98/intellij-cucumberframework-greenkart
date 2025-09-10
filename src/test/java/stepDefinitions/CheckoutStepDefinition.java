package stepDefinitions;


import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageobjects.CheckoutPage;
import utils.TestContextSetup;

public class CheckoutStepDefinition {

    public WebDriver driver;
    public String landingpageproductname;
    public String Offerpageproductname;
    public TestContextSetup testContext;
    public CheckoutPage checkout;

    public CheckoutStepDefinition(TestContextSetup testContext){
        this.testContext=testContext;
        this.driver = testContext.driver;
        this.checkout=testContext.pageobject.getcheckoutpage();

    }


    @Then("verify user has ability to enter promo code and place the order")
    public void verify_user_has_ability_to_enter_promo_code_and_place_the_order() {
        Assert.assertTrue(checkout.verifypromobtn());
        Assert.assertTrue(checkout.verifyplaceorder());
    }
    @Then("^User proceeds to Checkout and validate the (.+) items in checkout page$")
    public void user_proceeds_to_checkout(String name)throws InterruptedException {

        checkout.checkoutitems();
    }



}
