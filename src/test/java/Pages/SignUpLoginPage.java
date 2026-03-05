package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignUpLoginPage extends baseclass {
    private WebDriverWait wait;

    private final By newUserHeader = By.xpath("//h2[normalize-space()='New User Signup!']");
    private final By nameInput = By.xpath("//input[@data-qa='signup-name']");
    private final By emailInput = By.xpath("//input[@data-qa='signup-email']");
    private final By signupBtn = By.xpath("//button[@data-qa='signup-button']");
    private final By loginEmailInput = By.xpath("//input[@data-qa='login-email']");
    private final By loginPasswordInput = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa='login-button']");
    private final By loginHeader = By.xpath("//h2[normalize-space()='Login to your account']");
    private final By loginErrorMessage = By.xpath("//p[normalize-space()='Your email or password is incorrect!']");
    private final By emailExistsError = By.xpath("//p[normalize-space()='Email Address already exist!']");

    
    public SignUpLoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isNewUserSignupVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(newUserHeader)).isDisplayed();
    }


    public void enterLoginEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmailInput)).sendKeys(email);
    }

    public void enterLoginPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPasswordInput)).sendKeys(password);
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean isEmailExistsErrorVisible() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(emailExistsError)).isDisplayed();
    }

    public void enterNameEmailAndSubmit(String name, String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(signupBtn)).click();
    }
    
    public boolean isLoginToAccountVisible() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader)).isDisplayed();
    }

    public boolean isLoginErrorVisible() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMessage)).isDisplayed();
}
}
