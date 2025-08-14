package DemoQATest.test.positive_case.alerts_frames_windows.alerts;

import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static utilities.AlertUtility.*;

public class ConfirmationAlertTest extends BaseTest {
    @Test
    public void testConfirmationAlert() {
        var alertsPage = homePage.goToAlertsFramesWindowsCard().clickAlerts();
        alertsPage.clickConfirmationAlertButton();
        dismissAlert();
        String actualConfirmationResult = alertsPage.getConfirmationResult();
        String expectedConfirmationResult = "You selected Cancel";
        Assert.assertEquals(actualConfirmationResult, expectedConfirmationResult,
                "\n You Did Not Select Cancel \n");
    }
}


