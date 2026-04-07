package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class TestCase3_OpenRegistrationPage extends BaseTest {

    @Test
    public void openRegistrationPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickJoinUs();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/auth/register"),
                "URL does not contain /auth/register. Actual URL: " + currentUrl);
    }
}