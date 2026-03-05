package testcases;


import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;

public class RegisterUser extends basetest {

    @Test
    public void completeUserRegistrationAndDeletion() {
        // Step 1: Launch browser (handled by @BeforeMethod in baseclass)
        WebDriver driver = this.driver;

        // Step 2: Navigate to url
//        driver.navigate().to("http://automationexercise.com");

        // Step 3: Verify that home page is visible successfully
        Homepage homepage = new Homepage(driver, wait);
        Assert.assertTrue(homepage.isHomeVisible(), "Home page is not visible");
        System.out.println("✓ Step 3: Home page is visible");


        // Step 4: Click on 'Signup / Login' button
        homepage.clickSignupLogin();
        System.out.println("✓ Step 4: Clicked on Signup/Login button");

        // Step 5: Verify 'New User Signup!' is visible
        SignUpLoginPage signupLoginPage = new SignUpLoginPage(driver, wait);
        Assert.assertTrue(signupLoginPage.isNewUserSignupVisible(), "New User Signup page is not visible");
        System.out.println("✓ Step 5: New User Signup page is visible");

        // Step 6: Enter name and email address
        String testName = "John Doe";
        String testEmail = "johndoe" + System.currentTimeMillis() + "@example.com";
        signupLoginPage.enterNameEmailAndSubmit(testName, testEmail);
        System.out.println("✓ Step 6: Entered name and email: " + testName + ", " + testEmail);

        // Step 7: Click 'Signup' button (handled in enterNameEmailAndSubmit)
        System.out.println("✓ Step 7: Clicked Signup button");

        // Step 8: Verify that 'ENTER ACCOUNT INFORMATION' is visible
        AccountCreationdetails accountCreation = new AccountCreationdetails(driver,wait);
        Assert.assertTrue(accountCreation.verifyAccountInformationVisibility(),
                "Account Information header is not visible");
        System.out.println("✓ Step 8: Enter Account Information header is visible");

        // Steps 9-13: Fill account details and create account
        accountCreation.completeAccountRegistration(
                "Mr",                      // Step 9: Title
                "Password@123",            // Password
                "15",                      // Day
                "5",                       // Month
                "1990",                    // Year
                "John",                    // Step 12: First Name
                "Doe",                     // Last Name
                "Tech Solutions",          // Company
                "123 Main Street",         // Address
                "Apt 4B",                  // Address2
                "United States",           // Country
                "California",              // State
                "San Francisco",           // City
                "94105",                   // Zipcode
                "9876543210"               // Mobile Number
        );
        System.out.println("✓ Step 9-12: Filled all account details");
        System.out.println("✓ Step 13: Clicked Create Account button");

        // Step 14: Verify that 'ACCOUNT CREATED!' is visible
        AccountCreatedConfirmation accountCreatedConfirmation = new AccountCreatedConfirmation(driver, wait);
        Assert.assertTrue(accountCreatedConfirmation.isAccountCreatedVisible(),
                "Account Created message is not visible");
        System.out.println("✓ Step 14: Account Created message is visible");

        // Step 15: Click 'Continue' button
        accountCreatedConfirmation.clickContinue();
        System.out.println("✓ Step 15: Clicked Continue button");

        Assert.assertTrue(homepage.isLoggedInAsVisible(),
                "Logged in as username is not visible");
        test.pass("Step 16: Logged in as username is visible");

        // Step 17: Click 'Delete Account' button
        DeleteUser deleteUser = new DeleteUser(driver, wait);
        deleteUser.clickLoggedInUser();
        deleteUser.clickDeleteAccount();
        System.out.println("✓ Step 17: Clicked Delete Account button");

        // Step 18: Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
        DeleteUserConfirmation deleteUserConfirmation = new DeleteUserConfirmation(driver , wait);
        Assert.assertTrue(deleteUserConfirmation.isAccountDeletedVisible(),
                "Account Deleted message is not visible");
        System.out.println("✓ Step 18a: Account Deleted message is visible");

        deleteUserConfirmation.clickContinue();
        System.out.println("✓ Step 18b: Clicked Continue button after account deletion");

        System.out.println("\n✓✓✓ Complete User Registration and Deletion Test Passed! ✓✓✓");
    }
}
