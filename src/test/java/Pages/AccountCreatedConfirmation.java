package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountCreatedConfirmation extends baseclass {

    private final By accountCreatedMessage =
            By.xpath("//b[normalize-space()='Account Created!']");

    private final By continueButton =
            By.xpath("//a[normalize-space()='Continue']");

    public AccountCreatedConfirmation(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickContinue() {
         wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public boolean isAccountCreatedVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(accountCreatedMessage)
        ).isDisplayed();
    }
}