package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.SignUpLoginPage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class inCorrectCredentials extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Login With Incorrect Credentials Test");
    }

    @Test
    public void verifyLoginWithIncorrectCredentials() {

        // Step 3: Verify home page is visible
        Homepage homepage = new Homepage(driver, wait);
        Assert.assertTrue(homepage.isHomeVisible(), "Home page not visible");
        test.pass("Home page is visible successfully");

        // Step 4: Click Signup/Login
        homepage.clickSignupLogin();
        test.pass("Clicked Signup/Login button");

        // Step 5: Verify Login to your account is visible
       SignUpLoginPage loginPage = new SignUpLoginPage(driver, wait);
       Assert.assertTrue(loginPage.isLoginToAccountVisible(),"'Login to your account' not visible");
       test.pass("'Login to your account' is visible");

         // Step 6: Enter incorrect email & password
        String invalidEmail = "wrongemail@test.com";
        String invalidPassword = "WrongPass123";

        loginPage.enterLoginEmail(invalidEmail);
        loginPage.enterLoginPassword(invalidPassword);
        test.pass("Entered incorrect email and password");

        // Step 7: Click login button
        loginPage.clickLoginButton();
        test.pass("Clicked login button");

        // Step 8: Verify error message
        Assert.assertTrue(loginPage.isLoginErrorVisible(),
        "Error message not displayed");
        test.pass("Error message 'Your email or password is incorrect!' is visible successfully");
    }
}