package entryAd;

import Pages.EntryAdPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class EntryAdTests extends BaseTests {
    @Test
    public void testEntryAd(){

        EntryAdPage entryAdPage = homePage.ClickEntryAd();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
         entryAdPage.closeAd();
         entryAdPage.pressClickHereBtn();
         assertEquals(entryAdPage.getEntryAdText(),"Entry Ad","error message");

    }
}
