package pagepkg1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    // Email Input Field
    @FindBy(xpath = "//input[@id='input-email']")
    public WebElement emailField;

    // Password Input Field
    @FindBy(xpath = "//input[@id='input-password']")
    public WebElement passwordField;

    // Login Button
    @FindBy(xpath = "//input[@value='Login']")
    public WebElement loginButton;

    // Error Message for Invalid Login
    @FindBy(xpath = "//div[contains(@class, 'alert-danger')]")
    public WebElement errorMessage;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Set Login Credentials
    public void setLoginDetails(String email, String pwd) {
        emailField.clear();
        emailField.sendKeys(email);
        passwordField.clear();
        passwordField.sendKeys(pwd);
    }

    // Click Login Button
    public void clickLoginButton() {
        loginButton.click();
    }

    // Check if Error Message is Displayed (For Negative Testing)
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}