package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class Homepage extends baseclass {

     WebDriver driver ;
     WebDriverWait wait;
     private final By girlImg = By.xpath("//img[@class='girl img-responsive']");
     private final By signupLoginLink = By.xpath("//i[@class='fa fa-lock']");;
     private final By contactUsLink = By.xpath("//a[@href='/contact_us']");
     private final By testCasesLink = By.xpath("//a[@href='/test_cases']");
     private final By productsLink = By.xpath("//a[@href='/products']");
     private final By loggedInAsText = By.xpath("//a[contains(text(), 'Logged in as')]");
     private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

     private final By subscriptionText = By.xpath("//h2[contains(text(),'Subscription')]");
     private final By subscriptionInput = By.id("susbscribe_email");
     private final By subscriptionButton = By.id("subscribe");
     private final By subscriptionSuccessMessage = By.xpath("//div[@id=\"success-subscribe\"]");


     public Homepage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isHomeVisible(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(girlImg)).isDisplayed();
    }

    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginLink)).click();
    }

    public boolean isLoggedInAsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInAsText)).isDisplayed();
    }

    public void clickLogout() {
    wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public void clickContactUs() {
        wait.until(ExpectedConditions.elementToBeClickable(contactUsLink)).click();
    }

    public void clickTestCases() {
        wait.until(ExpectedConditions.elementToBeClickable(testCasesLink)).click();
    }

    public void clickProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(productsLink)).click();
    }

    public void scrollToFooter() {
        // Scroll only to the SUBSCRIPTION section in footer
        By subscriptionHeader = By.xpath("//h2[text()='Subscription']");
        WebElement subscriptionSection = driver.findElement(subscriptionHeader);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", subscriptionSection);

        // Optional: scroll a little more to make input fully visible
        js.executeScript("window.scrollBy(0, -50);");
    }

    public boolean isSubscriptionTextVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionText)).isDisplayed();
    }

    public void enterSubscriptionEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionInput)).sendKeys(email);
    }

    public void clickSubscribeButton() {
        wait.until(ExpectedConditions.elementToBeClickable(subscriptionButton)).click();
    }

    public String getSubscriptionSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionSuccessMessage)).getText();
    }

}
