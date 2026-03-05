package Pages;

import Base.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountCreationdetails extends baseclass {
    private WebDriverWait wait;

    // Header locators
    private final By accountInfoHeader = By.xpath("//b[normalize-space()='Enter Account Information']");

    // Title/Gender locators
    private final By mrRadioButton = By.id("id_gender1");
    private final By mrsRadioButton = By.id("id_gender2");

    // Password and Date of Birth locators
    private final By passwordInput = By.id("password");
    private final By dateOfBirthDay = By.id("days");
    private final By dateOfBirthMonth = By.id("months");
    private final By dateOfBirthYear = By.id("years");

    // Newsletter and Offers locators
    private final By newsletterCheckbox = By.id("newsletter");
    private final By specialOffersCheckbox = By.id("optin");

    // Personal Details locators
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By companyInput = By.id("company");

    // Address Details locators
    private final By addressInput = By.id("address1");
    private final By address2Input = By.id("address2");
    private final By countryDropdown = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileNumberInput = By.id("mobile_number");

    // Create Account button
    private final By createAccountButton = By.xpath("//button[normalize-space()='Create Account']");

    /**
     * Constructor to initialize WebDriver and WebDriverWait
     */
    public AccountCreationdetails(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait != null ? wait : new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Verify Account Information Header is visible
     */
    public boolean verifyAccountInformationVisibility() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountInfoHeader)).isDisplayed();
    }

    /**
     * Select Title - Mr
     */
    public void selectTitleMr() {
        wait.until(ExpectedConditions.elementToBeClickable(mrRadioButton)).click();
    }

    /**
     * Select Title - Mrs
     */
    public void selectTitleMrs() {
        wait.until(ExpectedConditions.elementToBeClickable(mrsRadioButton)).click();
    }

    /**
     * Fill Password
     */
    public void fillPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
    }

    /**
     * Select Date of Birth - Day
     */
    public void selectDateOfBirthDay(String day) {
        WebElement dayDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dateOfBirthDay));
        Select select = new Select(dayDropdown);
        select.selectByValue(day);
    }

    /**
     * Select Date of Birth - Month
     */
    public void selectDateOfBirthMonth(String month) {
        WebElement monthDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dateOfBirthMonth));
        Select select = new Select(monthDropdown);
        select.selectByValue(month);
    }

    /**
     * Select Date of Birth - Year
     */
    public void selectDateOfBirthYear(String year) {
        WebElement yearDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dateOfBirthYear));
        Select select = new Select(yearDropdown);
        select.selectByValue(year);
    }

    /**
     * Check Newsletter checkbox
     */
    public void selectNewsletterCheckbox() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(newsletterCheckbox));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    /**
     * Check Special Offers checkbox
     */
    public void selectSpecialOffersCheckbox() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(specialOffersCheckbox));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    /**
     * Fill First Name
     */
    public void fillFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
    }

    /**
     * Fill Last Name
     */
    public void fillLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).sendKeys(lastName);
    }

    /**
     * Fill Company
     */
    public void fillCompany(String company) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(companyInput)).sendKeys(company);
    }

    /**
     * Fill Address
     */
    public void fillAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput)).sendKeys(address);
    }

    /**
     * Fill Address 2
     */
    public void fillAddress2(String address2) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(address2Input)).sendKeys(address2);
    }

    /**
     * Select Country from dropdown
     */
    public void selectCountry(String country) {
        WebElement countryDropdownElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
        Select select = new Select(countryDropdownElement);
        select.selectByVisibleText(country);
    }

    /**
     * Fill State
     */
    public void fillState(String state) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(stateInput)).sendKeys(state);
    }

    /**
     * Fill City
     */
    public void fillCity(String city) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cityInput)).sendKeys(city);
    }

    /**
     * Fill Zipcode
     */
    public void fillZipcode(String zipcode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipcodeInput)).sendKeys(zipcode);
    }

    /**
     * Fill Mobile Number
     */
    public void fillMobileNumber(String mobileNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileNumberInput)).sendKeys(mobileNumber);
    }

    /**
     * Click Create Account button
     */
    public void clickCreateAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(createAccountButton)).click();
    }

    /**
     * Complete Account Registration with all details
     */
    public void completeAccountRegistration(String title, String password, String day, String month, String year,
                                           String firstName, String lastName, String company, String address,
                                           String address2, String country, String state, String city,
                                           String zipcode, String mobileNumber) {

        // Select Title
        if ("Mr".equalsIgnoreCase(title)) {
            selectTitleMr();
        } else if ("Mrs".equalsIgnoreCase(title)) {
            selectTitleMrs();
        }

        // Fill Password
        fillPassword(password);

        // Select Date of Birth
        selectDateOfBirthDay(day);
        selectDateOfBirthMonth(month);
        selectDateOfBirthYear(year);

        // Select Checkboxes
        selectNewsletterCheckbox();
        selectSpecialOffersCheckbox();

        // Fill Personal Details
        fillFirstName(firstName);
        fillLastName(lastName);
        fillCompany(company);

        // Fill Address Details
        fillAddress(address);
        fillAddress2(address2);
        selectCountry(country);
        fillState(state);
        fillCity(city);
        fillZipcode(zipcode);
        fillMobileNumber(mobileNumber);

        // Click Create Account
        clickCreateAccount();
    }
}
