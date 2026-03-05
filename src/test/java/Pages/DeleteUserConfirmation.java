package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class DeleteUserConfirmation extends baseclass {
    private final By accountDeletedMessage = By.xpath("//b[normalize-space()='Account Deleted!']");
    private final By continueButton = By.xpath("//a[normalize-space()='Continue']");

    public DeleteUserConfirmation(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        if (driver != null) {
            this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
        }
    }

    public boolean isAccountDeletedVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountDeletedMessage)).isDisplayed();
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();

    }
}
