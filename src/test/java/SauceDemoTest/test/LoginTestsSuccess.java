package SauceDemoTest.test;
import static org.testng.Assert.*;
import SauceDemoPage.ProductsPage;
import SauceDemoTest.base.BaseTest;
import org.testng.annotations.Test;

public class LoginTestsSuccess extends BaseTest {

    @Test
    public void testLoginSuccess() {
        ProductsPage productsPage = loginPage.
                logIntoApplication("standard_user", "secret_sauce");
        assertTrue(productsPage.isProductsHeaderDisplayed(),
                "\n Products Header Is Not Displayed \n");
    }
}