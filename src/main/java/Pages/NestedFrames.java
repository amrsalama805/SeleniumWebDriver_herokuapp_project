package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFrames {

    private WebDriver driver;
    private String topFrame = "frame-top";
    private String bottomFrame = "frame-bottom";
    private String leftFrame = "frame-left";
    private By body = By.tagName("body");

    public NestedFrames(WebDriver driver){

        this.driver = driver;
    }

    public String getLeftText(){
        driver.switchTo().frame(topFrame);
        driver.switchTo().frame(leftFrame);
        String leftText =  driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return leftText;
    }

    public String getBottomText(){
        driver.switchTo().frame(bottomFrame);
        String bottomText = driver.findElement(body).getText();
        driver.switchTo().defaultContent();
        return bottomText;
    }
}
