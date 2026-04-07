package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CourseDetailsPage {
    WebDriver driver;
    WebDriverWait wait;

    By aboutSection = By.xpath("//*[contains(text(), 'حول الدورة التدريبية')]");

    public CourseDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isAboutSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(aboutSection)).isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}