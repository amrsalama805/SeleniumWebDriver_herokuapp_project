package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {
    private WebDriver driver;
    private By choseFileButton = By.id("file-upload");
    private By uploadButton = By.id("file-submit");
    private By uploadedFiles = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver){
        this.driver = driver;
    }

    public void uploadFile(String absolutePath){
        driver.findElement(choseFileButton).sendKeys(absolutePath);
        clickUpload();
    }

    private void clickUpload(){
        driver.findElement(uploadButton).click();
    }

    public String getUploadedFileName(){
       return driver.findElement(uploadedFiles).getText();
    }

}
