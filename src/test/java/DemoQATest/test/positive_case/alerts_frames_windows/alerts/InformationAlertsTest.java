
package DemoQATest.test.positive_case.alerts_frames_windows.alerts;

import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static utilities.AlertUtility.*;

@Test
public class InformationAlertsTest extends BaseTest {

    public void testInformationAlert() {
        String expectedAlertText = "You clicked a button";
        var alertsPage = homePage.goToAlertsFramesWindowsCard().clickAlerts();
        alertsPage.clickInformationAlertButton();

        Assert.assertEquals(getAlertText(), expectedAlertText,
                "\n Actual & Expected Messages Do Not Match \n");
        acceptAlert();
    }


}
