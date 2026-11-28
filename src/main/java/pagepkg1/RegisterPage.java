package pagepkg1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
    WebDriver driver;

    // First Name
    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement firstName;

    // Last Name
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement lastName;

    // Email
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement email;

    // Telephone
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement telephone;

    // Password
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement password;

    // Password Confirm
    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement confirmPassword;

    // Privacy Policy Checkbox
    @FindBy(xpath = "//input[@name='agree']")
    WebElement privacyPolicy;

    // Continue Button
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;

    // --- Warning / Error Messages for Negative Testing ---
    @FindBy(xpath = "//div[contains(@class, 'alert-danger')]")
    public WebElement generalWarningMessage;

    @FindBy(xpath = "//input[@id='input-firstname']/following-sibling::div")
    public WebElement firstNameError;

    @FindBy(xpath = "//input[@id='input-email']/following-sibling::div")
    public WebElement emailError;

    @FindBy(xpath = "//input[@id='input-password']/following-sibling::div")
    public WebElement passwordError;

    // --- Logout & Login Links after successful registration ---
    @FindBy(xpath = "//a[@class='list-group-item'][text()='Logout']")
    public WebElement logoutLink;

    @FindBy(xpath = "//a[@class='list-group-item'][text()='Login']")
    public WebElement loginSideLink;

    // Constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Enter Registration Details
    public void enterRegistrationDetails(String fname, String lname, String mail, String phone, String pwd) {
        firstName.clear();
        firstName.sendKeys(fname);
        
        lastName.clear();
        lastName.sendKeys(lname);
        
        email.clear();
        email.sendKeys(mail);
        
        telephone.clear();
        telephone.sendKeys(phone);
        
        password.clear();
        password.sendKeys(pwd);
        
        confirmPassword.clear();
        confirmPassword.sendKeys(pwd);
    }

    // Click Privacy Policy & Continue
    public void clickPrivacyPolicy() {
        if (!privacyPolicy.isSelected()) {
            privacyPolicy.click();
        }
    }

    public void clickContinue() {
        continueButton.click();
    }

    // Method to Logout and go to Login page after successful registration
    public void navigateToLoginAfterRegistration() {
        logoutLink.click();
        loginSideLink.click();
    }

    // Helper Method to Check Warnings
    public boolean isWarningDisplayed() {
        try {
            return generalWarningMessage.isDisplayed() || 
                   firstNameError.isDisplayed() || 
                   emailError.isDisplayed() || 
                   passwordError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}