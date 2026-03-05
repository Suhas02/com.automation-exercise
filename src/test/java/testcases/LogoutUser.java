package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.SignUpLoginPage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class LogoutUser extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Logout User Test");
    }

    @Test
    public void verifyUserLogout() {

        // Step 3: Verify Home Page is visible
        Homepage homepage = new Homepage(driver, wait);
        Assert.assertTrue(homepage.isHomeVisible(), "Home page not visible");
        test.pass("Home page is visible successfully");

        // Step 4: Click Signup/Login
        homepage.clickSignupLogin();
        test.pass("Clicked Signup/Login button");

        // Step 5: Verify 'Login to your account' is visible
        SignUpLoginPage loginPage = new SignUpLoginPage(driver, wait);
        Assert.assertTrue(loginPage.isLoginToAccountVisible(),
        "'Login to your account' not visible");
        test.pass("'Login to your account' is visible");

        // Step 6: Enter correct email & password
        String email = "johnnny@test.com";
        String password = "johnnny@test.com";

        loginPage.enterLoginEmail(email);
        loginPage.enterLoginPassword(password);
        test.pass("Entered correct email and password");

        // Step 7: Click Login button
        loginPage.clickLoginButton();
        test.pass("Clicked login button");

        // Step 8: Verify 'Logged in as username' is visible
        Assert.assertTrue(homepage.isLoggedInAsVisible(),
        "'Logged in as username' not visible");
        test.pass("'Logged in as username' is visible");

        // Step 9: Click Logout button
        homepage.clickLogout();
        test.pass("Clicked Logout button");

        // Step 10: Verify user navigated back to login page
        Assert.assertTrue(loginPage.isLoginToAccountVisible(),
        "User not navigated to login page after logout");
        test.pass("User successfully navigated to Login page after logout");
    }
}