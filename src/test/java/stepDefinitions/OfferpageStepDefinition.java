package stepDefinitions;

import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobjects.LandingPage;
import pageobjects.OffersPage;
import utils.TestContextSetup;

import java.time.Duration;
import java.util.Set;

public class OfferpageStepDefinition {

    public TestContextSetup textcontext;
    public String offerpageproductname;

    public OfferpageStepDefinition(TestContextSetup textcontext) {
        this.textcontext = textcontext;
    }

    public void switchToOfferPage() {
        LandingPage lp = textcontext.pageobject.getlandingpage();
        lp.selecttopdeals();
        textcontext.generiutils.switchtochildwindow();
    }

    @Then("^user searched for (.+)shortname in offer page$")
    public void user_searched_for_name_shortname_in_offer_page(String shortname) {
        LandingPage lp = textcontext.pageobject.getlandingpage();
        lp.selecttopdeals();
        textcontext.generiutils.switchtochildwindow();

        OffersPage op = textcontext.pageobject.getOffersPage();
        op.searchtext(shortname);

        offerpageproductname = op.getproducrtname();
        System.out.println(offerpageproductname + ": extracted from offer page");
    }

    @Then("validate product name in offers page matches with landing page")
    public void validate_product_name_in_offers_page_matches_with_landing_page() {
        Assert.assertEquals(offerpageproductname, textcontext.landingpageproductname, "Product name mismatch between landing and offer pages");
        textcontext.driver.quit();
    }
}
