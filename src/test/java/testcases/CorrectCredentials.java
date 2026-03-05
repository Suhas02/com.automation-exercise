package testcases;

import Base.baseclass;
import Pages.*;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class CorrectCredentials extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Login With Correct Credentials Test");
    }

    @Test
    public void verifyLoginWithCorrectCredentials() {

        // Step 3: Verify home page is visible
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
        test.pass("Step 6: Entered correct email and password");

        // Step 7: Click login button using page object (FIXED)
        loginPage.clickLoginButton();
        test.pass("Step 7: Clicked login button");

        // Step 8: Verify Logged in as username is visible (FIXED - using explicit wait)
        Assert.assertTrue(homepage.isLoggedInAsVisible(),
                "User is not logged in");
        test.pass("Step 8: User logged in successfully and 'Logged in as username' is visible");

        // Step 9: Click Delete Account
        DeleteUser deleteUser = new DeleteUser(driver, wait);
        deleteUser.clickDeleteAccount();
        test.pass("Clicked Delete Account");

        // Step 10: Verify ACCOUNT DELETED
        DeleteUserConfirmation confirmation =
                new DeleteUserConfirmation(driver, wait);

        Assert.assertTrue(confirmation.isAccountDeletedVisible(),
                "Account not deleted");

        test.pass("Account deleted successfully");
    }
}