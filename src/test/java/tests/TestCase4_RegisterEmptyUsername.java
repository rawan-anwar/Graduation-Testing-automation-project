package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupPage;

public class TestCase4_RegisterEmptyUsername extends BaseTest {

    @Test
    public void registerWithEmptyUsername() {
        HomePage homePage = new HomePage(driver);
        homePage.clickJoinUs();

        SignupPage signupPage = new SignupPage(driver);
        signupPage.registerWithEmptyUsername("test@example.com", "123456");

        Assert.assertTrue(signupPage.isUsernameRequiredMessageDisplayed(),
                "Username required message not displayed");
    }
}