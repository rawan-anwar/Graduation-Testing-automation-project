package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CoursesPage;
import pages.CourseDetailsPage;

public class TestCase2_OpenCourseDetails extends BaseTest {

    @Test
    public void openCourseDetails() {
        HomePage homePage = new HomePage(driver);
        homePage.clickAllCourses();

        CoursesPage coursesPage = new CoursesPage(driver);
        Assert.assertTrue(coursesPage.isCoursesPageDisplayed(), "Courses page did not load");

        coursesPage.clickFirstCourse();

        CourseDetailsPage detailsPage = new CourseDetailsPage(driver);
        Assert.assertTrue(detailsPage.getCurrentUrl().contains("/course"), "Course details page did not open");

        Assert.assertTrue(detailsPage.isAboutSectionDisplayed(), "About course section is not displayed");
    }
}