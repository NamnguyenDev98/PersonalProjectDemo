package DemoQATest.test.positive_case.elements.dynamic_wait;
import DemoQATest.base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;


public class ExplicitWaitTest extends BaseTest {
    @Test
    public void testVisibleAfterButtonText() {
        var dynamicPage = homePage.goToElements().clickDynamicProperties();
        String actualText = dynamicPage.getVisibleAfterButtonText();
        String expectedText = "Visible After 5 Seconds";
        assertEquals(actualText, expectedText,
                "\n Actual & Expected Text Do Not Match \n");
    }

}