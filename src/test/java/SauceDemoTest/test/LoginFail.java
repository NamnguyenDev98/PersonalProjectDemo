package SauceDemoTest.test;

import SauceDemoTest.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginFail extends BaseTest {

    @Test
    public void testLoginErrorMessage() {
        loginPage.setUsername("standard_user");
        loginPage.setPassword("xyz3400");
        loginPage.clickLoginButton();
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(actualMessage.contains("Epic sadface"));
    }
}