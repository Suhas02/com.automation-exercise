package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestCasesPage extends baseclass {
    private WebDriverWait wait;

    private final By testCasesHeader = By.xpath("//h2[normalize-space()='Test Cases']");

    public TestCasesPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isTestCasesPageVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(testCasesHeader)).isDisplayed();
    }
}
