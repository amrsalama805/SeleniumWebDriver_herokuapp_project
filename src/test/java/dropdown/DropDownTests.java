package dropdown;

import Pages.DropDownPage;
import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class DropDownTests extends BaseTests {
    @Test
    public void testDropDown(){
        DropDownPage dropDownPage = homePage.ClickDropDown();
        dropDownPage.SelectFromDropDown("Option 1");
        var selectedoptions = dropDownPage.getSelectedOptions();
        assertEquals(selectedoptions.size(),1,"Message Error");
        assertTrue(selectedoptions.contains("Option 1"),"Message error");

    }
}
