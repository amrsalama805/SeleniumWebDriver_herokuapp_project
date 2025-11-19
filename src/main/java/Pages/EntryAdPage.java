package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntryAdPage {

    private WebDriver driver;
    private By closeElement = By.xpath("//p[text()=\"Close\"]");
    private By entryAdWordElement = By.xpath("//h3[text()=\"Entry Ad\"]");
    private By clickHereButton = By.id("restart-ad");

    public EntryAdPage(WebDriver driver){
        this.driver = driver;

    }

    public void closeAd(){
        driver.findElement(closeElement).click();
    }

    public void pressClickHereBtn(){
        driver.findElement(clickHereButton).click();

    }

    public String getEntryAdText(){
       return driver.findElement(entryAdWordElement).getText();
    }
}
