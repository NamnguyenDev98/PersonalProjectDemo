package DemoQATest.test.positive_case.widgets;

import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SelectOneDropDownTests extends BaseTest {

    @Test
    public void testSelectOneDropDown() {
        var selectMenuPage = homePage.goToWidgets().clickSelectMenu();

        // Chọn "Mr."
        selectMenuPage.selectOneOption("Mr.");

        // Kiểm tra giá trị đã chọn
        String actualSelected = selectMenuPage.getSelectedOneOption();
        Assert.assertEquals(actualSelected, "Mr.", "\n Giá trị chọn không đúng! \n");
    }
}