package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DeleteUser extends baseclass {

    private final By loggedInUser = By.xpath("//i[@class='fa fa-user']");
    private final By deleteExisitingUser = By.xpath("//a[normalize-space()='Delete Account']");

    public DeleteUser(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        if (driver != null) {
            this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
        }
    }

    public void clickLoggedInUser() {
        wait.until(ExpectedConditions.elementToBeClickable(loggedInUser)).click();
    }

    public void clickDeleteAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteExisitingUser)).click();
    }
}
