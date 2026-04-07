package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CoursesPage;

public class TestCase11_CourseCardsUI extends BaseTest {

    @Test
    public void verifyCourseCardsUI() {
        HomePage homePage = new HomePage(driver);
        homePage.clickAllCourses();

        CoursesPage coursesPage = new CoursesPage(driver);
        Assert.assertTrue(coursesPage.isCoursesPageDisplayed(), "Courses page did not load");

        Assert.assertTrue(coursesPage.isCourseImageDisplayed(), "Course image is missing");
        Assert.assertTrue(coursesPage.isCourseTitleDisplayed(), "Course title is missing");
        Assert.assertTrue(coursesPage.isInstructorNameDisplayed(), "Instructor name is missing");
        Assert.assertTrue(coursesPage.isSubscribeButtonDisplayed(), "Subscribe button is missing");
    }
}