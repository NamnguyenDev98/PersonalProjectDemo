package DemoQATest.test.positive_case.alerts_frames_windows.frames;

import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FramesBigboxTest extends BaseTest {

    @Test
    public void testFramesBigBox() {
        var framesPage = homePage.goToAlertsFramesWindowsCard().clickFrames();
        String actualBigBoxText = framesPage.getTextInBigFrame();
        String expectedBigBoxText = "This is a sample page";
        Assert.assertEquals(actualBigBoxText, expectedBigBoxText,
                "\n Actual & Expected Text Do Not Match \n");
        String actualHeaderText = framesPage.getHeaderFramesText();
        String expectedHeaderText = "Frames";
        Assert.assertEquals(actualHeaderText, expectedHeaderText,
                "\n Acutal & Expected Header Text Do Not Match \n");
    }


}