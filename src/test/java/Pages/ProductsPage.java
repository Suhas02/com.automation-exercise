package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage extends baseclass {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By allProductsHeader = By.xpath("//h2[normalize-space()='All Products']");
    private final By productList = By.xpath("//div[@class='features_items']//div[@class='product-image-wrapper']");
    private final By firstViewProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By searchedProductsHeader = By.xpath("//h2[text()='Searched Products']");


    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isAllProductsPageVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeader)).isDisplayed();
    }

    public boolean isProductListVisible() {
        List<WebElement> products = driver.findElements(productList);
        return !products.isEmpty();
    }

    public void clickFirstViewProduct() {
        // 1. Find the actual WebElement first
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(firstViewProduct));
        try {
            // 2. Try the standard click
            element.click();
        } catch (Exception e) {
            System.out.println("Normal click failed, switching to JavaScript click...");
            // 3. Pass the 'element' (WebElement), NOT 'firstViewProduct' (By locator)
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public void enterProductNameAndSearch(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).sendKeys(productName);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public boolean isSearchedProductsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProductsHeader)).isDisplayed();
    }

    public boolean areSearchedProductsVisible() {
        List<WebElement> products = driver.findElements(productList);

        if (products.isEmpty()) {
            return false;
        }

        System.out.println("Searched Products:");
        for (WebElement product : products) {
            // Print only product name, assuming it is inside <p> or <h2> inside product wrapper
            String name = product.findElement(By.tagName("p")).getText();
            System.out.println("- " + name);
        }
        return true;
    }
}