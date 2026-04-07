package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FooterPage;

public class TestCase9_LinkedInLink extends BaseTest {

    @Test
    public void verifyLinkedInLink() {
        FooterPage footerPage = new FooterPage(driver);
        footerPage.clickLinkedIn();

        String url = footerPage.getNewTabUrl();
        Assert.assertTrue(url.contains("linkedin.com"), "URL does not contain linkedin.com. Actual: " + url);
    }
}