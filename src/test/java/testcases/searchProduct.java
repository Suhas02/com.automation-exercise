package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.ProductsPage;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;


public class searchProduct extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Search Product Test");
    }

    @Test(description = "TC09: Verify product search functionality")
    public void verifyProductSearch() {

        // Initialize page objects
        Homepage homepage = new Homepage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);

        // Step 3: Verify home page is visible
        Assert.assertTrue(homepage.isHomeVisible(), "Home page is not visible");
        test.pass("Home page is visible successfully");

        // Step 4: Click on 'Products' button
        homepage.clickProducts();
        test.pass("Clicked on Products button");

        // Step 5: Verify user is navigated to ALL PRODUCTS page
        Assert.assertTrue(productsPage.isAllProductsPageVisible(), "ALL PRODUCTS page is not visible");
        test.pass("User navigated to ALL PRODUCTS page successfully");

        // Step 6: Enter product name in search input and click search button
        String productName = "Blue Top";
        productsPage.enterProductNameAndSearch(productName);
        test.pass("Entered product name '" + productName + "' and clicked search button");

        // Step 7: Verify 'SEARCHED PRODUCTS' is visible
        Assert.assertTrue(productsPage.isSearchedProductsVisible(), "'SEARCHED PRODUCTS' header is not visible");
        test.pass("'SEARCHED PRODUCTS' is visible");

        // Step 8: Verify all products related to search are visible
        Assert.assertTrue(productsPage.areSearchedProductsVisible(), "No searched products are visible");
        test.pass("All products related to search are visible");
    }
}