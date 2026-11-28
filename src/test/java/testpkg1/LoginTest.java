package testpkg1;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import basepkg1.ReporterClas1;
import basepkg1.base;
import pagepkg1.LoginPage;
import utilitiispkg1.ExcelUtil1;

public class LoginTest extends base {
    LoginPage loginPage;

    @DataProvider(name = "loginExcelData")
    public Object[][] getExcelData() throws IOException {
        String excelPath = "D:\\data.xlsx";
        return ExcelUtil1.getTestData(excelPath, "Sheet1");
    }

    @Test(dataProvider = "loginExcelData", priority = 1)
    public void verifyLogin(String email, String password) throws InterruptedException, IOException {
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        
        test = extent.createTest("Login Test for: " + email);
        
        loginPage = new LoginPage(driver);
        loginPage.setLoginDetails(email, password);
        Thread.sleep(2000);
        
        loginPage.clickLoginButton();
        System.out.println("Executed for: " + email);

        Thread.sleep(3000);
        String currentUrl = driver.getCurrentUrl();

        // VALID USER CHECK (Positive Test)
        if (email.equals("Binu234@gmail.com")) {
            if (currentUrl.contains("route=account/account")) {
                test.pass("Login successful for valid user: " + email);
            } else {
                String screenshotName = "LoginFailed_" + email;
                ReporterClas1.screenshotmethodString(driver, screenshotName);
                String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
                test.addScreenCaptureFromPath(fullPath);
                test.fail("Login failed for valid user: " + email);
                Assert.fail("Login failed for valid user: " + email);
            }
        } 
     // INVALID USER CHECK (Negative Test / Bug Finding Approach)
        else {
            if (loginPage.isErrorMessageDisplayed() || currentUrl.contains("route=account/login")) {
                test.pass("Negative test passed: Login failed appropriately with error message for invalid user: " + email);
            } else {
                String screenshotName = "UnexpectedLogin_" + email;
                ReporterClas1.screenshotmethodString(driver, screenshotName);
                String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
                test.addScreenCaptureFromPath(fullPath);
                test.warning("Bug Found: Invalid user managed to login or no error shown for: " + email);
            }
        }}}