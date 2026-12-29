package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void wrongPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "123");
        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"));
    }
}