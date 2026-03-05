package testcases;

import Base.baseclass;
import Pages.Homepage;
import Pages.ProductsPage;
import Pages.ProductDetails;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ExtentManager;

public class productVerification extends baseclass {

    private ExtentTest test;

    @BeforeClass
    public void setupTest() {
        test = ExtentManager.createTest("Verify Product Details Page");
    }

    @Test
    public void verifyProductDetails() {

    // Step 3: Verify home page visible
    Homepage homepage = new Homepage(driver, wait);
    Assert.assertTrue(homepage.isHomeVisible(), "Home page is not visible");
    test.pass("Home page is visible successfully");

    // Step 4: Click Products
    homepage.clickProducts();
    test.pass("Clicked on Products button");

    // Step 5: Verify ALL PRODUCTS page visible
    ProductsPage productsPage = new ProductsPage(driver, wait);
    Assert.assertTrue(productsPage.isAllProductsPageVisible(), "ALL PRODUCTS page not visible");
    test.pass("User navigated to ALL PRODUCTS page successfully");

    // Step 6: Verify products list is visible
    Assert.assertTrue(productsPage.isProductListVisible(), "Products list is not visible");
    test.pass("Products list is visible");

    // Step 7: Click first View Product
    productsPage.clickFirstViewProduct();
    test.pass("Clicked on View Product of first product");

    // Step 8: Verify user landed on product detail page
    ProductDetails productDetails = new ProductDetails(driver, wait);
    Assert.assertTrue(productDetails.isProductDetailPageVisible(), 
            "User not landed on product detail page");
    test.pass("User landed on product detail page");

    // Step 9: Verify product details visible
    Assert.assertTrue(productDetails.verifyAllProductDetails(), 
            "Some product details are missing");
    test.pass("Product details verified: name, category, price, availability, condition, brand");
}
}