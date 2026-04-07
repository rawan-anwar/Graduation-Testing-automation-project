package tests;

import org.testng.annotations.Test;
import pages.HomePage;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TestCase1_Search extends BaseTest {

    @Test
    public void searchWithValidKeyword() {
        HomePage homePage = new HomePage(driver);
        homePage.searchFor("كيف تنضم الي البنك");

        // استنى 3 ثواني عشان الصفحة الجديدة تظهر (لو ظهرت)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));

        // اطبع الـ URL والـ Title
        System.out.println("After search - URL: " + driver.getCurrentUrl());
        System.out.println("After search - Title: " + driver.getTitle());

        // استنى 5 ثواني عشان تشوفي المتصفح بنفسك
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}