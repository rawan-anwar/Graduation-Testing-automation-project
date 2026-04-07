package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    By searchInput = By.xpath("//input[@type='search']");
    By menuButton = By.cssSelector("button[class*='menu']");
    By allCoursesLink = By.xpath("//a[contains(text(),'الدورات التدريبية')]");
    By joinUsButton = By.xpath("//a[contains(text(),'حساب جديد')]");
    By loginLink = By.xpath("//a[contains(text(),'تسجيل الدخول')]");
    By cartIcon = By.xpath("//a[contains(@href, '/cart')]");


    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void searchFor(String keyword) {
        wait.until(ExpectedConditions.elementToBeClickable(searchInput)).click();
        driver.findElement(searchInput).sendKeys(keyword);
        driver.findElement(searchInput).sendKeys(Keys.ENTER);
    }

    public boolean isKeywordInSearchResults(String keyword) {
        By resultLocator = By.xpath("//*[contains(text(), '" + keyword + "')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultLocator)).isDisplayed();
    }

    public void clickAllCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(allCoursesLink)).click();
    }

    public void clickJoinUs() {
        wait.until(ExpectedConditions.elementToBeClickable(joinUsButton)).click();
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }


    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public boolean isCourseInCart(String courseName) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), '" + courseName + "')]"))).isDisplayed();
    }
}