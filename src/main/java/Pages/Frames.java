package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Frames {

    private WebDriver driver;
    private By nestedFramesLink = By.linkText("Nested Frames");

    public Frames(WebDriver driver){
        this.driver = driver;

    }
     public NestedFrames ClickNestedFramesLink(){
        driver.findElement(nestedFramesLink).click();
        return new NestedFrames(driver);
     }
}
