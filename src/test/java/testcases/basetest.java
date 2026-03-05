package testcases;

import Base.baseclass;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class basetest extends baseclass {

    protected ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Base Test - WebDriver Initialization");
        test.info("Starting base test to verify WebDriver initialization");
    }

    @Test(description = "Verify WebDriver is initialized successfully")
    public void verifyDriverInitialization() {

        test.info("WebDriver instance: " + driver);

        Assert.assertNotNull(driver, "WebDriver is not initialized");

        String currentUrl = driver.getCurrentUrl();
        test.info("Current URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("automationexercise"),
                "Expected URL not loaded");

        test.pass("WebDriver initialized and correct URL loaded successfully");
    }
}























































































//package testcases;
//
//import Base.baseclass;
//import com.aventstack.extentreports.ExtentTest;
//import org.openqa.selenium.WebDriver;
//import org.testng.Assert;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import utils.ExtentManager;
//
//public class basetest extends baseclass {
//    protected ExtentTest test;
//
//    @BeforeClass
//    public void setupTest() {
//        test = ExtentManager.createTest("Base Test - WebDriver Initialization");
//        test.info("Starting base test to verify WebDriver initialization");
//    }
//
//    @Test
//    public void verifyDriverInitialization() {
//        test.info("WebDriver instance: " + driver);
//        Assert.assertNotNull(driver, "WebDriver is not initialized");
//        test.pass("WebDriver is initialized successfully");
//    }
//
//    /**
//     * Test: Verify WebDriver is initialized in setUp
//     */
//    @Test(priority = 1, description = "Test to verify WebDriver is initialized")
//    public void testWebDriverInitialization() {
//        Assert.assertNotNull(driver, "WebDriver is not initialized");
//        System.out.println("WebDriver is initialized successfully");
//    }
//
//    /**
//     * Test: Verify browser window is maximized
//     */
//    @Test(priority = 2, description = "Test to verify browser window is maximized")
//    public void testBrowserWindowMaximized() {
//        Assert.assertNotNull(driver.manage().window(), "Window object is null");
//        System.out.println("Browser window is maximized successfully");
//    }
//
//    /**
//     * Test: Verify implicit wait is set
//     */
//    @Test(priority = 3, description = "Test to verify implicit wait timeout is configured")
//    public void testImplicitWaitConfiguration() {
//        Assert.assertNotNull(driver.manage().timeouts(), "Timeout object is null");
//        System.out.println("Implicit wait of 10 seconds is configured successfully");
//    }
//
//    /**
//     * Test: Verify correct URL is loaded
//     */
//    @Test(priority = 4, description = "Test to verify correct URL is loaded")
//    public void testCorrectURLLoaded() {
//        String currentUrl = driver.getCurrentUrl();
//        Assert.assertTrue(currentUrl.contains("automationexercise"), "Correct URL is not loaded");
//        System.out.println("Correct URL loaded: " + currentUrl);
//    }
//
//    /**
//     * Test: Verify browser type from config
//     */
//    @Test(priority = 5, description = "Test to verify browser is launched correctly")
//    public void testBrowserLaunched() {
//        WebDriver testDriver = driver;
//        Assert.assertNotNull(testDriver, "Browser is not launched");
//        String browserName = testDriver.getClass().getSimpleName();
//        Assert.assertTrue(browserName.contains("Driver"), "Browser driver is not valid");
//        System.out.println("Browser launched successfully: " + browserName);
//    }
//
//
//
//}

