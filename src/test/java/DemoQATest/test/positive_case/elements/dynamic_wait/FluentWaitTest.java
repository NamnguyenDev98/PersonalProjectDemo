package DemoQATest.test.positive_case.elements.dynamic_wait;
import DemoQATest.base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;


public class FluentWaitTest extends BaseTest {
    @Test
    public void testProgressBar() {
        var progressBarPage = homePage.goToWidgets().clickProgressBar();
        progressBarPage.clickStartButton();
        String actualValue = progressBarPage.getProgressValue();
        String expectedValue = "100%";
        assertEquals(actualValue, expectedValue,
                "\n Value Is Not 100% \n");
    }
}