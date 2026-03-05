package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetails extends baseclass {
    private WebDriverWait wait;

    private final By productName = By.xpath("//div[@class='product-information']/h2");
    private final By category = By.xpath("//p[contains(text(),'Category')]");
    private final By price = By.xpath("//span[contains(text(),'Rs.')]");
    private final By availability = By.xpath("//b[contains(text(),'Availability')]");
    private final By condition = By.xpath("//b[contains(text(),'Condition')]");
    private final By brand = By.xpath("//b[contains(text(),'Brand')]");

    public ProductDetails(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductDetailPageVisible() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed();
   }
   
    public boolean isProductNameVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed();
    }

    public boolean isCategoryVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(category)).isDisplayed();
    }

    public boolean isPriceVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(price)).isDisplayed();
    }

    public boolean isAvailabilityVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(availability)).isDisplayed();
    }

    public boolean isConditionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(condition)).isDisplayed();
    }

    public boolean isBrandVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(brand)).isDisplayed();
    }
    
    public boolean verifyAllProductDetails() {
        return isProductNameVisible()
                && isCategoryVisible()
                && isPriceVisible()
                && isAvailabilityVisible()
                && isConditionVisible()
                && isBrandVisible();
    }
}