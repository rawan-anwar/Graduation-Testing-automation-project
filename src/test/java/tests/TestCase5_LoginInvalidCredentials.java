package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class TestCase5_LoginInvalidCredentials extends BaseTest {

    @Test
    public void loginWithInvalidCredentials() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wronguser", "wrongpass");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message not displayed for invalid credentials");
    }
}