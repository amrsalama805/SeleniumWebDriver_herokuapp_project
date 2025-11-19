package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage {

    private WebDriver driver;
    private By alertButton = By.xpath("//button[contains(.,'Alert')]");
    private By confirmButton = By.xpath("//button[contains(.,'Confirm')]");
    private By promptButton = By.xpath("//button[contains(.,'Prompt')]");
    private By result = By.id("result");


    public JavaScriptAlertsPage(WebDriver driver){
        this.driver = driver;

    }

    public  void triggerAlert(){
        driver.findElement(alertButton).click();
    }
    public  void triggerConfirm(){
        driver.findElement(confirmButton).click();
    }
    public  void triggerPrompt(){
        driver.findElement(promptButton).click();
    }
    public  void alert_clickAccept(){
        driver.switchTo().alert().accept();
    }
    public  void alert_clickDismiss(){
        driver.switchTo().alert().dismiss();
    }
    public  void alert_sendText(String text){
        driver.switchTo().alert().sendKeys(text);
    }
    public  String alert_getText(){
        return driver.switchTo().alert().getText();
    }
    public String getResult(){
       return driver.findElement(result).getText();
    }

}
