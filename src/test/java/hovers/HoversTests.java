package hovers;

import Pages.HoversPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HoversTests extends BaseTests {

    @Test
    public void TestHovers(){
        HoversPage hoversPage = homePage.ClickHovers();

        HoversPage.FigureCaption figureCaption = hoversPage.hoverOverFigure(1);


        assertTrue(figureCaption.isCaptionDisplayed(),"Message Error");
        assertEquals(figureCaption.GetName(),"name: user1","Message Error");
        assertEquals(figureCaption.GetLinkText(),"View profile","Message Error");
        assertTrue(figureCaption.GetLink().endsWith("/users/1"),"Message Error");


    }
}
