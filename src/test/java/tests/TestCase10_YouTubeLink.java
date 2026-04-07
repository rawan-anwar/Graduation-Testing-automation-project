package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FooterPage;

public class TestCase10_YouTubeLink extends BaseTest {

    @Test
    public void verifyYouTubeLink() {
        FooterPage footerPage = new FooterPage(driver);
        footerPage.clickYouTube();

        String url = footerPage.getNewTabUrl();
        Assert.assertTrue(url.contains("youtube.com"), "URL does not contain youtube.com. Actual: " + url);
    }
}