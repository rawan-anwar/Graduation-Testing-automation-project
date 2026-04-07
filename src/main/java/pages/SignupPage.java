package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignupPage {
    WebDriver driver;
    WebDriverWait wait;

    By emailField = By.xpath("//input[@type='email']");
    By passwordField = By.xpath("//input[@type='password']");
    By createButton = By.xpath("//button[contains(text(),'انشاء')]");
    By usernameError = By.xpath("//*[contains(text(),'اسم المستخدم مطلوب')]");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void registerWithEmptyUsername(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(createButton).click();
    }

    public boolean isUsernameRequiredMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameError)).isDisplayed();
    }
}