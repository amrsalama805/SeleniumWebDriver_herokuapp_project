package filesUpload;

import Pages.FileUploadPage;
import Pages.HomePage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FilesUploadTests extends BaseTests {

    @Test
    public void testFileUpload(){

        String absolutePath = "C:\\Users\\elnour tech\\Desktop\\java projects\\SeleniumWebDriver\\resources\\amr.txt";
        FileUploadPage fileUploadPage = homePage.ClickFileUpload();
        fileUploadPage.uploadFile(absolutePath);
        assertEquals(fileUploadPage.getUploadedFileName(),"amr.txt","file name is not correct");

    }

}
