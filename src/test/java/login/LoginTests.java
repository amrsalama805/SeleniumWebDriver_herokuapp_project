package login;

import Pages.HomePage;
import Pages.Login;
import Pages.SecureArea;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginTests extends BaseTests {


   @Test
  public void testSuccessLogin(){

      Login login = homePage.ClickFormAuth();
      login.EnterUserName("tomsmith");
      login.EnterPassword("SuperSecretPassword!");
      SecureArea secureArea = login.ClickLogin();

      assertTrue(secureArea.GetMessage().contains("You logged into a secure area"),"Message error"); 
  }


}
