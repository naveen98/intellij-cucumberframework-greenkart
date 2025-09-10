package utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class GenericUtils
{

    public WebDriver driver;
    public GenericUtils(WebDriver driver){

        this.driver=driver;


    }
    public void switchtochildwindow(){

        // Wait for new tab/window and switch to it
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(driver.getWindowHandle())) {
               driver.switchTo().window(handle);
                break;
            }
        }
    }
}
