package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.SignUpLoginPage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class existingUser extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Register Existing User Test");
    }

    @Test
    public void verifyExistingUserSignup() {

        // Step 3: Verify Home Page is visible
        Homepage homepage = new Homepage(driver, wait);
        Assert.assertTrue(homepage.isHomeVisible(), "Home page not visible");
        test.pass("Home page is visible successfully");

        // Step 4: Click Signup/Login
        homepage.clickSignupLogin();
        test.pass("Clicked Signup/Login button");

        // Step 5: Verify 'New User Signup!' is visible
        SignUpLoginPage signUpPage = new SignUpLoginPage(driver, wait);
        Assert.assertTrue(signUpPage.isNewUserSignupVisible(),
                "'New User Signup!' not visible");
        test.pass("'New User Signup!' section is visible");

        // Step 6: Enter name and already registered email
        String name = "Test User";
        String existingEmail = "test123@test.com"; // Must already be registered

        signUpPage.enterNameEmailAndSubmit(name, existingEmail);
        test.pass("Entered name and existing email, clicked Signup button");

        // Step 7-8: Verify error 'Email Address already exist!' is visible
        Assert.assertTrue(signUpPage.isEmailExistsErrorVisible(),
        "Error 'Email Address already exist!' not displayed");
        test.pass("Error 'Email Address already exist!' is displayed successfully");
    }
}