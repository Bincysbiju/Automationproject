package testpkg1;

import org.testng.Assert;
import org.testng.annotations.Test;
import basepkg1.ReporterClas1;
import basepkg1.base;
import pagepkg1.RegisterPage;

public class RegisterTest extends base {

    // 1. Negative Test: Weak Password Validation
    @Test(priority = 1)
    public void verifyWeakPasswordRestriction() {
        try {
            test = extent.createTest("1. User Registration - Negative Test (Weak Password Check)");
            
            driver.manage().deleteAllCookies();
            driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
            Thread.sleep(3000);

            RegisterPage reg = new RegisterPage(driver);
            String uniqueEmail = "bincy" + System.currentTimeMillis() + "@gmail.com";
            
            reg.enterRegistrationDetails("Bincy", "Mol", uniqueEmail, "9876543210", "1234");
            reg.clickPrivacyPolicy();
            Thread.sleep(1000);

            String screenshotName = "Bug_WeakPassword_Entered";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";

            reg.clickContinue();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("route=account/register") || reg.isWarningDisplayed()) {
                System.out.println("Weak Password Test: Passed (Rejected)");
                test.pass("Negative Test Passed: System correctly rejected weak password.");
            } else {
                test.addScreenCaptureFromPath(fullPath);
                System.out.println("Weak Password Test: Warning (Bug found)");
                test.fail("Bug Found: Demo site accepted weak password ('1234')!");
            }
        } catch (Exception e) {
            test.fail("Exception in Weak Password Test: " + e.getMessage());
        }
    }

    // 2. Negative Test: Single Character First Name Validation
    @Test(priority = 2)
    public void verifyInvalidFirstNameRestriction() {
        try {
            test = extent.createTest("2. User Registration - Negative Test (Single Character First Name)");
            
            driver.manage().deleteAllCookies();
            driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
            Thread.sleep(3000);

            RegisterPage reg = new RegisterPage(driver);
            String uniqueEmail = "bincy" + System.currentTimeMillis() + "@gmail.com";
            
            reg.enterRegistrationDetails("B", "Mol", uniqueEmail, "9876543210", "Password123!");
            reg.clickPrivacyPolicy();
            Thread.sleep(1000);

            String screenshotName = "Bug_SingleCharFirstName_Entered";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";

            reg.clickContinue();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("route=account/register") || reg.isWarningDisplayed()) {
                System.out.println("Invalid First Name Test: Passed (Rejected)");
                test.pass("Negative Test Passed: System correctly rejected single character in First Name.");
            } else {
                test.addScreenCaptureFromPath(fullPath);
                System.out.println("Invalid First Name Test: Warning (Bug found)");
                test.fail("Bug Found: System accepted single character input ('B') for First Name!");
            }
        } catch (Exception e) {
            test.fail("Exception in First Name Test: " + e.getMessage());
        }
    }

    // 3. Negative Test: Single Character Last Name Validation
    @Test(priority = 3)
    public void secondNameRestriction() {
        try {
            test = extent.createTest("3. User Registration - Negative Test (Single Character Last Name)");
            
            driver.manage().deleteAllCookies();
            driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
            Thread.sleep(3000);

            RegisterPage reg = new RegisterPage(driver);
            String uniqueEmail = "bincy" + System.currentTimeMillis() + "@gmail.com";
            
            reg.enterRegistrationDetails("Bincy", "M", uniqueEmail, "9876543210", "Password123!");
            reg.clickPrivacyPolicy();
            Thread.sleep(1000);

            String screenshotName = "Bug_SingleCharLastName_Entered";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";

            reg.clickContinue();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("route=account/register") || reg.isWarningDisplayed()) {
                System.out.println("Invalid Last Name Test: Passed (Rejected)");
                test.pass("Negative Test Passed: System correctly rejected single character in Last Name.");
            } else {
                test.addScreenCaptureFromPath(fullPath);
                System.out.println("Invalid Last Name Test: Warning (Bug found)");
                test.fail("Bug Found: System accepted single character input ('M') for Last Name!");
            }
        } catch (Exception e) {
            test.fail("Exception in Last Name Test: " + e.getMessage());
        }
    }

    // 4. Negative Test: Alphanumeric First Name Validation
    @Test(priority = 4)
    public void alphaNumericRestriction() {
        try {
            test = extent.createTest("4. User Registration - Negative Test (Alphanumeric Name Validation)");
            
            driver.manage().deleteAllCookies();
            driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
            Thread.sleep(3000);

            RegisterPage reg = new RegisterPage(driver);
            String uniqueEmail = "bincy" + System.currentTimeMillis() + "@gmail.com";
            
            reg.enterRegistrationDetails("Bin123", "Mol", uniqueEmail, "9876543210", "Password123!");
            reg.clickPrivacyPolicy();
            Thread.sleep(1000);

            String screenshotName = "Bug_AlphaNumericName_Entered";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";

            reg.clickContinue();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("route=account/register") || reg.isWarningDisplayed()) {
                System.out.println("Alphanumeric Name Test: Passed (Rejected)");
                test.pass("Negative Test Passed: System correctly rejected digits in first name.");
            } else {
                test.addScreenCaptureFromPath(fullPath);
                System.out.println("Alphanumeric Name Test: Warning (Bug found)");
                test.fail("Bug Found: System accepted alphanumeric input ('Bin123') for First Name!");
            }
        } catch (Exception e) {
            test.fail("Exception in First Name Test: " + e.getMessage());
        }
    }

    // 5. Negative Test: Invalid Phone Number Validation
    @Test(priority = 5)
    public void verifyInvalidphone() {
        try {
            test = extent.createTest("5. User Registration - Negative Test (Phone Number Length Validation)");
            
            driver.manage().deleteAllCookies();
            driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
            Thread.sleep(3000);

            RegisterPage reg = new RegisterPage(driver);
            String uniqueEmail = "bincy" + System.currentTimeMillis() + "@gmail.com";
            
            reg.enterRegistrationDetails("Bincysbiju", "Mol", uniqueEmail, "987654321", "Password123!");
            reg.clickPrivacyPolicy();
            Thread.sleep(1000);

            String screenshotName = "Bug_InvalidPhone_Entered";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";

            reg.clickContinue();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("route=account/register") || reg.isWarningDisplayed()) {
                System.out.println("Invalid Phone Test: Passed (Rejected)");
                test.pass("Negative Test Passed: System correctly rejected phone number with less than 10 digits.");
            } else {
                test.addScreenCaptureFromPath(fullPath);
                System.out.println("Invalid Phone Test: Warning (Bug found)");
                test.fail("Bug Found: System accepted invalid phone number ('987654321')!");
            }
        } catch (Exception e) {
            test.fail("Exception in Phone Number Test: " + e.getMessage());
        }
    }

    // 6. Positive Test: Valid Registration, Logout & Navigate to Login Page
    @Test(priority = 6)
    public void verifySuccessfulRegistration() {
        try {
            test = extent.createTest("6. User Registration - Positive Test (Valid Data & Logout-Login Navigation)");
            
            driver.manage().deleteAllCookies();
            driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
            Thread.sleep(3000);

            RegisterPage reg = new RegisterPage(driver);
            String uniqueEmail = "veena" + System.currentTimeMillis() + "@gmail.com";
            reg.enterRegistrationDetails("Bincy", "Mol", uniqueEmail, "9876543210", "Password123!");
            Thread.sleep(2000);
            
            reg.clickPrivacyPolicy();
            Thread.sleep(1000);
            reg.clickContinue();
            Thread.sleep(3000);

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("route=account/success")) {
                System.out.println("Positive Registration: Passed");
                test.pass("Registration successful with valid unique email: " + uniqueEmail);
                
                try {
                    reg.navigateToLoginAfterRegistration();
                    Thread.sleep(2000);
                    System.out.println("Successfully logged out and navigated to Login page.");
                    test.info("Successfully navigated to Login page after successful registration.");
                } catch (Exception e) {
                    System.out.println("Navigation to login failed: " + e.getMessage());
                }
                
            } else {
                String screenshotName = "Registration_Positive_Failed";
                ReporterClas1.screenshotmethodString(driver, screenshotName);
                String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
                test.addScreenCaptureFromPath(fullPath);
                test.fail("Registration failed for valid user.");
                Assert.fail("Positive registration test failed.");
            }
        } catch (Exception e) {
            test.fail("Exception in Positive Test: " + e.getMessage());
        }
    }
}