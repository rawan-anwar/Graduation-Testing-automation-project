package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CoursesPage {
    WebDriver driver;
    WebDriverWait wait;

    By courseCards = By.cssSelector(".course-card, [class*='course']");
    By firstCourse = By.xpath("(//div[contains(@class, 'course')])[1]");

    public CoursesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    public void clickFirstCourse() {
        wait.until(ExpectedConditions.elementToBeClickable(firstCourse)).click();
    }
    public void subscribeToFirstCourse() {
        wait.until(ExpectedConditions.elementToBeClickable(firstCourse)).click();

        By subscribeButton = By.xpath("//button[contains(text(),'اشتراك')]");
        wait.until(ExpectedConditions.elementToBeClickable(subscribeButton)).click();
    }

    public boolean isCoursesPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(courseCards)).isDisplayed();
    }

    public boolean isCourseImageDisplayed() {
        return driver.findElements(By.cssSelector("img[alt*='course'], img[class*='course']")).size() > 0;
    }

    public boolean isCourseTitleDisplayed() {
        return driver.findElements(By.cssSelector("h3, .course-title")).size() > 0;
    }

    public boolean isInstructorNameDisplayed() {
        return driver.findElements(By.xpath("//*[contains(text(),'مدرب') or contains(@class,'instructor')]")).size() > 0;
    }

    public boolean isSubscribeButtonDisplayed() {
        return driver.findElements(By.xpath("//button[contains(text(),'اشتراك')]")).size() > 0;
    }

}
