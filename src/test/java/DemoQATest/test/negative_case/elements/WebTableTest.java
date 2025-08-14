package DemoQATest.test.negative_case.elements;

import DemoQAPage.elements.WebTablesPage;
import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebTableTest extends BaseTest {

    @Test
    public void testAddRecordWithInvalidEmail () {
        WebTablesPage webTablePage = homePage.goToElements().clickWebTables();
        webTablePage.clickAddButton();
        webTablePage.setFirstName("John");
        webTablePage.setLastName("Doe");
        webTablePage.setEmail("invalid-email-format");
        webTablePage.setAge("30");
        webTablePage.setSalary("50000");
        webTablePage.setDepartment("QA");
        webTablePage.clickSubmit();
        // Verify email error
        Assert.assertTrue(webTablePage.isEmailErrorDisplayed(),
                "Expected email field to show validation error for invalid format.");
    }
    @Test
    public void testDeleteRecord() {
        WebTablesPage webTablePage = homePage.goToElements().clickWebTables();
        String emailToDelete = "alden@example.com";
        // Verify record exists before deleting
        Assert.assertTrue(webTablePage.isRecordPresent(emailToDelete),
                "Record should be present before deletion");
        // Delete record
        webTablePage.deleteRecordByEmail(emailToDelete);
        // Verify record no longer exist
        Assert.assertFalse(webTablePage.isRecordPresent(emailToDelete),
                "Record should not be present after deletion");
    }
}
