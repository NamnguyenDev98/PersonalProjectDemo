package DemoQATest.test.positive_case.forms;

import DemoQAPage.forms.PracticeFormPage;
import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RadioButtonTest extends BaseTest {

    @Test
    public void testRadioButton() {
        PracticeFormPage formsPage = homePage.goToForms().clickPracticeForm();
        formsPage.clickMaleRadioButton();
        boolean isMaleRadioButtonSelected = formsPage.isMaleSelected();
        Assert.assertTrue(isMaleRadioButtonSelected,
                "\n Male Radio Button Is Not Selected \n");
    }
}