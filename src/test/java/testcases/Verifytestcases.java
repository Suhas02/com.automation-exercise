package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.TestCasesPage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class Verifytestcases extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Verify Test Cases Page Navigation");
    }

    @Test
    public void verifyTestCasesNavigation() {

        // Initialize page objects
        Homepage homepage = new Homepage(driver, wait);
        TestCasesPage testCasesPage = new TestCasesPage(driver, wait);

        // Step 3: Verify home page visible
        Assert.assertTrue(homepage.isHomeVisible(),
                "Home page is not visible");
        test.pass("Home page is visible successfully");

        // Step 4: Click Test Cases
        homepage.clickTestCases();
        test.pass("Clicked on Test Cases button");

        // Step 5: Verify navigation to Test Cases page
        Assert.assertTrue(testCasesPage.isTestCasesPageVisible(),
                "User not navigated to Test Cases page");
        test.pass("User navigated to Test Cases page successfully");
    }
}