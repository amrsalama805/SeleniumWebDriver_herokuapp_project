package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.sql.Driver;

public class HomePage {
    private WebDriver driver;
    //private By formAuth= By.linkText("Form Authentication");

    public HomePage(WebDriver driver){
        this.driver=driver;
    }

    public Login ClickFormAuth(){
        ClickLink("Form Authentication");
        return new Login(driver);
    }

    public DropDownPage ClickDropDown(){
        ClickLink("Dropdown");
        return new DropDownPage(driver);
    }

    public HoversPage ClickHovers(){
        ClickLink("Hovers");
        return new HoversPage( driver);

    }

    public KeyPressPage ClickkeyPress(){
        ClickLink("Key Presses");
        return new KeyPressPage(driver);
    }

    public JavaScriptAlertsPage ClickJavascriptAlerts(){
        ClickLink("JavaScript Alerts");
        return new JavaScriptAlertsPage(driver);
    }

    public FileUploadPage ClickFileUpload(){
        ClickLink("File Upload");
        return new FileUploadPage(driver);
    }

    public EntryAdPage ClickEntryAd(){
        ClickLink("Entry Ad");
        return new EntryAdPage(driver);
    }

    public Frames ClickFrames(){
        ClickLink("Frames");
        return new Frames(driver);
    }



    private void ClickLink (String LinkText){

        driver.findElement(By.linkText(LinkText)).click();
    }
}
