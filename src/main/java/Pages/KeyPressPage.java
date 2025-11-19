package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class KeyPressPage {
    private WebDriver driver;
    private By input = By.id("target");
    private By result = By.id("result");

    public KeyPressPage(WebDriver driver){
        this.driver=driver;
    }

    public void SendText(String text){
        driver.findElement(input).sendKeys(text);
    }

    public String GetText(){
       return driver.findElement(result).getText();
    }
}
