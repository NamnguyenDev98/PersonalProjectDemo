package DemoQATest.test.positive_case.alerts_frames_windows.alerts;
import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static utilities.AlertUtility.*;

@Test
public class PromptAlertTest extends BaseTest {

    public void testPromptAlert() {
        String alertText = "Selenium With Java";
        String expectedResult = "You entered " + alertText;

        var alertsPage = homePage.goToAlertsFramesWindowsCard().clickAlerts();
        alertsPage.clickPromptAlertButton();
        setAlertText(alertText);
        acceptAlert();
        String actualResult = alertsPage.getPromptAlertResult();
        Assert.assertEquals(actualResult, expectedResult,
                "\n Actual & Expected Results Do Not Match \n");
    }
}