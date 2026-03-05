package testcases;

import Base.baseclass;
import Pages.Homepage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;


public class Subscription extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Footer Subscription Test");
    }

    @Test(description = "TC10: Verify subscription functionality in footer")
    public void verifySubscriptionFooter() {

        // Initialize page object
        Homepage homepage = new Homepage(driver, wait);

        // Step 3: Verify home page is visible
        Assert.assertTrue(homepage.isHomeVisible(), "Home page is not visible");
        test.pass("Home page is visible successfully");

        // Step 4: Scroll down to footer
        homepage.scrollToFooter();
        test.pass("Scrolled down to footer");

        // Step 5: Verify 'SUBSCRIPTION' text
        Assert.assertTrue(homepage.isSubscriptionTextVisible(), "'SUBSCRIPTION' text not visible");
        test.pass("'SUBSCRIPTION' text is visible");

        // Step 6: Enter email address and click arrow button
        String email = "testemail@example.com";
        homepage.enterSubscriptionEmail(email);
        homepage.clickSubscribeButton();
        test.pass("Entered email '" + email + "' and clicked subscribe button");

        // Step 7: Verify success message
        String successMsg = homepage.getSubscriptionSuccessMessage();
        Assert.assertTrue(successMsg.contains("You have been successfully subscribed!"),
                "Subscription success message not visible");
        test.pass("Success message 'You have been successfully subscribed!' is visible");
    }
}