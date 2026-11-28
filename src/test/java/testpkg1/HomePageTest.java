package testpkg1;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import basepkg1.base;
import basepkg1.ReporterClas1;
import pagepkg1.HomePage;

public class HomePageTest extends base {
    HomePage homePage;

    @BeforeMethod
    public void setupHomePage() {
        driver.get("https://tutorialsninja.com/demo/");
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void verifyHomePageLogo() throws IOException, InterruptedException {
        test = extent.createTest("HomePage - Logo Validation Test");

        if (homePage.isLogoDisplayed()) {
            System.out.println("Logo Displayed");
            test.pass("TutorialsNinja Logo is displayed successfully on Home Page.");
        } else {
            String screenshotName = "HomePage_Logo_Failed";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
            test.addScreenCaptureFromPath(fullPath);
            test.fail("HomePage Logo is NOT displayed.");
            Assert.fail("HomePage Logo is NOT displayed.");
        }
    }

    @Test(priority = 2)
    public void verifySearchFunctionality() throws IOException, InterruptedException {
        test = extent.createTest("HomePage - Search Functionality Test");

        homePage.enterSearchProduct("MacBook");
        
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("search=MacBook")) {
            System.out.println("Search Passed");
            test.pass("Search functionality executed successfully for product: MacBook");
        } else {
            String screenshotName = "Search_Failed";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
            test.addScreenCaptureFromPath(fullPath);
            test.fail("Search functionality failed.");
            Assert.fail("Search functionality failed.");
        }
    }

    @Test(priority = 3)
    public void verifyCurrencySelection() throws IOException, InterruptedException {
        test = extent.createTest("HomePage - Currency Switcher Test");

        homePage.selectEuroCurrency();
        String symbol = homePage.getCurrentCurrencySymbolText();

        if (symbol.contains("€")) {
            System.out.println("Currency: " + symbol);
            test.pass("Currency changed to Euro (€) successfully.");
        } else {
            String screenshotName = "Currency_Failed";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
            test.addScreenCaptureFromPath(fullPath);
            test.fail("Failed to change currency to Euro.");
            Assert.fail("Failed to change currency to Euro.");
        }
    }

    @Test(priority = 4)
    public void verifyHeaderButtons() throws IOException {
        test = extent.createTest("HomePage - Header Elements Validation Test");

        boolean isMyAccountPresent = homePage.isMyAccountMenuDisplayed();
        boolean isWishListPresent = homePage.isWishListDisplayed();
        boolean isCartPresent = homePage.isShoppingCartDisplayed();
        boolean isCheckoutPresent = homePage.isCheckoutDisplayed();

        if (isMyAccountPresent && isWishListPresent && isCartPresent && isCheckoutPresent) {
            System.out.println("Header Buttons Displayed");
            test.pass("All Header Buttons (My Account, Wish List, Cart, Checkout) are displayed correctly.");
        } else {
            String screenshotName = "HeaderButtons_Failed";
            ReporterClas1.screenshotmethodString(driver, screenshotName);
            String fullPath = System.getProperty("user.dir") + "\\screenshot\\" + screenshotName + ".png";
            test.addScreenCaptureFromPath(fullPath);
            test.fail("One or more Header Buttons are missing.");
            Assert.fail("One or more Header Buttons are missing.");
        }
    }
}