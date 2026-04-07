package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class TestCase6_LoginEmptyFields extends BaseTest {

    @Test
    public void loginWithEmptyFields() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLoginWithoutData();

        Assert.assertTrue(loginPage.isValidationMessageDisplayed(),
                "Validation message for empty fields not displayed");
    }
}