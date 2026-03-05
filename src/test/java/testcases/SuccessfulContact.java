package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.ContactUsPage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

import java.io.File;

public class SuccessfulContact extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Contact Us Form Test");
    }

    @Test
    public void verifyContactUsFormSubmission() {

        Homepage homepage = new Homepage(driver, wait);
        ContactUsPage contactPage = new ContactUsPage(driver, wait);

        // Step 3
        Assert.assertTrue(homepage.isHomeVisible(),
                "Home page not visible");
        test.pass("Home page is visible successfully");

        // Step 4
        homepage.clickContactUs();
        test.pass("Clicked Contact Us button");

        // Step 5
        Assert.assertTrue(contactPage.isGetInTouchVisible(),
                "'GET IN TOUCH' not visible");
        test.pass("'GET IN TOUCH' is visible");

        // Step 6
        contactPage.enterContactDetails(
                "Test User",
                "testuser@test.com",
                "Automation Subject",
                "This is a test message"
        );
        test.pass("Entered contact form details");

        // Step 7
        File file = new File("src/test/resources/testfile.txt");
        contactPage.uploadFile(file.getAbsolutePath());
        test.pass("File uploaded successfully");

        // Step 8
        contactPage.clickSubmit();
        test.pass("Clicked Submit button");

        // Step 9
        contactPage.acceptAlert();
        test.pass("Alert accepted successfully");

        // Step 10
        Assert.assertTrue(contactPage.isSuccessMessageVisible(),
                "Success message not displayed");
        test.pass("Success message verified");

        // Step 11
        contactPage.clickHome();
        Assert.assertTrue(homepage.isHomeVisible(),
                "Did not navigate back to Home page");
        test.pass("Navigated back to Home page successfully");
    }
}