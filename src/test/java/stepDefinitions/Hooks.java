package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.TestContextSetup;

import java.io.File;
import java.io.IOException;

public class Hooks {
    TestContextSetup testcontext;
    public Hooks(TestContextSetup testcontext){

        this.testcontext=testcontext;

    }
    @After
    public void Afterscenario() throws IOException {
        testcontext.testbase.webdrivermanager().quit();

    }

    @AfterStep
    public void addscreenshot(Scenario scenario) throws IOException {

        WebDriver driver=testcontext.testbase.webdrivermanager();
        if(scenario.isFailed()){
            File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            byte[] filecontent= FileUtils.readFileToByteArray(src);
            scenario.attach(filecontent,"image/png","image");
        }

    }
}
