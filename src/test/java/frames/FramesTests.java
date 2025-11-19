package frames;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FramesTests extends BaseTests {
    @Test
    public void testFrames(){
       var nestedFrames = homePage.ClickFrames().ClickNestedFramesLink();
        assertEquals(nestedFrames.getLeftText(),"LEFT","error MSG") ;
        assertEquals(nestedFrames.getBottomText(),"BOTTOM","error MSG") ;
    }
}
