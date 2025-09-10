package utils;

import org.openqa.selenium.WebDriver;
import pageobjects.PageObjectManager;

import java.io.IOException;

public class TestContextSetup {
    public WebDriver driver;
    public String landingpageproductname;
    public PageObjectManager pageobject;
    public TestBase testbase;
    public GenericUtils generiutils;

    public TestContextSetup() throws IOException {


        testbase=new TestBase();
        driver = testbase.webdrivermanager();
        pageobject = new PageObjectManager(driver);
        generiutils = new GenericUtils(driver);

    }

}
