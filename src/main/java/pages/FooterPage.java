package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;

public class FooterPage {
    WebDriver driver;
    WebDriverWait wait;

    By facebookIcon = By.xpath("//a[contains(@href, 'facebook.com')]");
    By linkedinIcon = By.xpath("//a[contains(@href, 'linkedin.com')]");
    By youtubeIcon = By.xpath("//a[contains(@href, 'youtube.com')]");

    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickFacebook() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(facebookIcon));
        wait.until(ExpectedConditions.elementToBeClickable(facebookIcon)).click();
    }

    public void clickLinkedIn() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(linkedinIcon));
        wait.until(ExpectedConditions.elementToBeClickable(linkedinIcon)).click();
    }

    public void clickYouTube() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(youtubeIcon));
        wait.until(ExpectedConditions.elementToBeClickable(youtubeIcon)).click();
    }

    public String getNewTabUrl() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        String url = driver.getCurrentUrl();
        driver.close();
        driver.switchTo().window(tabs.get(0));
        return url;
    }
}