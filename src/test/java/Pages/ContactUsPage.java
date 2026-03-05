package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ContactUsPage(WebDriver driver, WebDriverWait wait) {
    this.driver = driver;
    this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
     }

    private final By getInTouchHeader =
            By.xpath("//h2[normalize-space()='Get In Touch']");

    private final By nameInput = By.name("name");
    private final By emailInput = By.name("email");
    private final By subjectInput = By.name("subject");
    private final By messageInput = By.name("message");
    private final By uploadFileInput = By.name("upload_file");
    private final By submitButton = By.name("submit");

    private final By successMessage =
            By.xpath("//div[contains(text(),'Success! Your details have been submitted successfully.')]");

    private final By homeButton =
            By.xpath("//a[normalize-space()='Home']");

    public boolean isGetInTouchVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(getInTouchHeader)
        ).isDisplayed();
    }

    public void enterContactDetails(String name, String email,
                                    String subject, String message) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(subjectInput).sendKeys(subject);
        driver.findElement(messageInput).sendKeys(message);
    }

    public void uploadFile(String filePath) {
    wait.until(ExpectedConditions.presenceOfElementLocated(uploadFileInput)).sendKeys(filePath);
    }

    public void clickSubmit() {
    wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void clickHome() {
    wait.until(ExpectedConditions.elementToBeClickable(homeButton)).click();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    public boolean isSuccessMessageVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).isDisplayed();
    }

}