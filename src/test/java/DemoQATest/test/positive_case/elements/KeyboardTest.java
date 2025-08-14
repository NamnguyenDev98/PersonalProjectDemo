package DemoQATest.test.positive_case.elements;
import DemoQATest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardTest extends BaseTest {

    @Test
    public void testApplicationUsingKeyboard() {
        var textBoxPage = homePage.goToElements().clickTextBox();
        textBoxPage.setFullName("Nguyễn Thành Nam");
        textBoxPage.setEmail("namntn98@gmail.com");
        textBoxPage.setCurrentAddress("1234 Thanh Khê");
        textBoxPage.setCurrentAddress("Đà Nẵng");
        textBoxPage.setCurrentAddress("Việt Nam");
        textBoxPage.clickSubmitButton();
        String actualAddress = textBoxPage.getCurrentAddress();
        Assert.assertTrue(actualAddress.contains("Đà Nẵng"),
                "\n Actual Address Does Not Contain Đà Nẵng \n");
    }
}