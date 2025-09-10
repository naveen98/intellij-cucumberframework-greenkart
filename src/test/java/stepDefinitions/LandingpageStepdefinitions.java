package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pageobjects.LandingPage;
import utils.TestContextSetup;

import java.io.IOException;
import java.time.Duration;

public class LandingpageStepdefinitions {
    public WebDriver driver;
    public String landingPageProductName;
    public String offerPageProductName;
    TestContextSetup testcontext;
    LandingPage lp;


    public LandingpageStepdefinitions(TestContextSetup testcontext) {
        this.testcontext = testcontext;
        this.lp =testcontext.pageobject.getlandingpage();
    }

    @Given("user is on greenkart landing page")
    public void user_is_on_greenkart_landing_page() throws IOException {
       // textcontext.driver = textcontext.testbase.webdrivermanager();
        Assert.assertTrue(lp.getTitleLandingPage().contains("GreenKart"));
    }

    @When("^user searched with shortname (.+) and extracted actual name of the product$")
    public void user_searched_with_shortname_name_and_extracted_actual_name_of_the_product(String shortname) {
       // lp = textcontext.pageobject.getlandingpage();
        lp.searchtext(shortname);

        // Wait for dynamic product result using WebDriverWait
        WebDriverWait wait = new WebDriverWait(testcontext.driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[contains(text(),'" + shortname + "')]")));

        testcontext.landingpageproductname = lp.getproducrtname().split("-")[0].trim();
        System.out.println(testcontext.landingpageproductname + ": extracted from home page");
    }

    @When("Added {string} items of the selected product to cart")
    public void added_items_of_the_selected_product_to_cart(String quantity) {
    lp.incrementQuantity(Integer.parseInt(quantity));
    lp.addtocarts();
    }
}
