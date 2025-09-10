package cucumberOptions;

import io.cucumber.java.it.Data;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features="src/test/java/features",glue="stepDefinitions",monochrome = true,dryRun = false,tags = " @placeorder or   @offerpage ",
        plugin = {"html:target/cucumber.html","json:target/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        "rerun:target/failed-scenarios.txt"}
)
public class TestngTestRunners extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel=true)
    public Object[][]scenarios(){
        return super.scenarios();
    }
}
