package keyPress;

import Pages.KeyPressPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class KeyPressTests extends BaseTests {

    @Test
    public void TestKeyPress(){
       KeyPressPage keyPressPage= homePage.ClickkeyPress();
       keyPressPage.SendText("b");
       assertEquals(keyPressPage.GetText(),"You entered: B","wrong result");
    }
}
