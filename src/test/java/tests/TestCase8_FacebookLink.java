package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FooterPage;

public class TestCase8_FacebookLink extends BaseTest {

    @Test
    public void verifyFacebookLink() {
        FooterPage footerPage = new FooterPage(driver);
        footerPage.clickFacebook();

        String url = footerPage.getNewTabUrl();
        Assert.assertTrue(url.contains("facebook.com"), "URL does not contain facebook.com. Actual: " + url);
    }
}