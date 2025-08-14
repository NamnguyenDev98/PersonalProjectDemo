package DemoQATest.test.negative_case.widgets;

import DemoQATest.base.BaseTest;
import DemoQAPage.widgets.AutoCompletePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AutoCompleteTest extends BaseTest {

    @Test
    public void testNoSuggestionForInvalidValue() {
        AutoCompletePage autoCompletePage = homePage
                .goToWidgets()
                .clickAutoComplete();

        autoCompletePage.enterMultipleValue("abcdefxyz");

        Assert.assertTrue(autoCompletePage.hasNoSuggestion(),
                "Expected no suggestion for invalid input.");
    }
}
