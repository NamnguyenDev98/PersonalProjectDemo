package DemoQATest.test.negative_case.forms;

import DemoQAPage.forms.PracticeFormPage;
import DemoQATest.base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PracticeFormTest extends BaseTest {

    @Test
    public void testRequiredFieldsValidation() {
        By firstNameField = By.id("firstName");
        By lastNameField = By.id("lastName");
        By userNumberField = By.id("userNumber");
        By genderRadio = By.cssSelector("input[name='gender']");

        PracticeFormPage practiceFormPage = homePage.goToForms().clickPracticeForm();

        practiceFormPage.clickSubmit(); // Nên dùng click thường, không JS

        Assert.assertTrue(practiceFormPage.isFieldInvalid(firstNameField),
                "First Name should be required");

        Assert.assertTrue(practiceFormPage.isFieldInvalid(lastNameField),
                "Last Name should be required");

        Assert.assertTrue(practiceFormPage.isFieldInvalid(userNumberField),
                "Mobile Number should be required");
        Assert.assertTrue(practiceFormPage.isFieldInvalid(genderRadio),
                "Gender should be required");
    }
}
