package DemoQATest.test.positive_case.elements;

import DemoQAPage.elements.WebTablesPage;
import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.ExcelUtility;

import java.io.File;

public class WebTablesExcelTest extends BaseTest {

    @DataProvider(name = "webTableData")
    public Object[][] getWebTableData() {
        String filePath = System.getProperty("user.dir")
                + File.separator + "testdata"
                + File.separator + "WebTablesData.xlsx";
        System.out.println("Reading Excel from: " + filePath);
        System.out.println("File exists: " + new File(filePath).exists());
        return ExcelUtility.readExcelData(filePath, "Sheet1");
    }

    @Test(dataProvider = "webTableData")
    public void testAddMultipleRecords(String firstName, String lastName, String email,
                                       String age, String salary, String department) {
        WebTablesPage webTablePage = homePage.goToElements().clickWebTables();

        webTablePage.clickAddButton();
        webTablePage.setFirstName(firstName);
        webTablePage.setLastName(lastName);
        webTablePage.setEmail(email);
        webTablePage.setAge(age);
        webTablePage.setSalary(salary);
        webTablePage.setDepartment(department);
        webTablePage.clickSubmit();

        Assert.assertTrue(webTablePage.isRecordPresent(email),
                "Record with email " + email + " should be present in the table.");
    }
}
