package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
    private WebDriver driver;
    private By UserName = By.id("username");
    private By Password = By.id("password");
    private By LoginBtn = By.cssSelector("#login> .radius");

    public Login(WebDriver driver){
        this.driver=driver;
    }

    public void EnterUserName(String userName){
        driver.findElement(UserName).sendKeys(userName);
    }
    public void EnterPassword(String pass){
        driver.findElement(Password).sendKeys(pass);
    }

    public SecureArea ClickLogin(){
        driver.findElement(LoginBtn).click();
        return new SecureArea(driver);
    }
}
