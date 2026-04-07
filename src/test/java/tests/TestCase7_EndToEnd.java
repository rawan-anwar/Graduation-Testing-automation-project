package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.CoursesPage;

public class TestCase7_EndToEnd extends BaseTest {

    @Test
    public void endToEndSubscribe() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("user@example.com", "password123"); // غيري البيانات

        homePage.clickAllCourses();

        CoursesPage coursesPage = new CoursesPage(driver);
        coursesPage.subscribeToFirstCourse();

        homePage.openCart();
        Assert.assertTrue(homePage.isCourseInCart("Power BI"), "Course not found in cart");
    }
}