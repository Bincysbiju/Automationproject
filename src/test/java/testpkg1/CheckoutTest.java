package testpkg1;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import basepkg1.ReporterClas1;
import basepkg1.base;
import pagepkg1.CartPage;
import pagepkg1.CheckoutPage;

public class CheckoutTest extends base {
    CartPage cartPage;
    CheckoutPage checkoutPage;

    private String captureFailureScreenshot(String screenshotName) throws IOException {
        ReporterClas1.screenshotmethodString(driver, screenshotName);
        return "../screenshot/" + screenshotName + ".png";
    }

    @Test(priority = 3)
    public void verifyCheckoutFlow() throws IOException {
        test = extent.createTest("Checkout - Stock Warning Report, Remove Unavailable & Re-Checkout");
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        cartPage.navigateToCartPage();

        if (cartPage.getCartItemCount() == 0) {
            driver.get("https://tutorialsninja.com/demo/index.php?route=product/product&product_id=28");
            driver.findElement(By.id("button-cart")).click();
            cartPage.navigateToCartPage();
        }

        try {
            cartPage.clickCheckout();
        } catch (Exception e) {
            driver.get("https://tutorialsninja.com/demo/index.php?route=checkout/checkout");
        }

        if (checkoutPage.hasWarningAlert()) {
            String warning = checkoutPage.getWarningAlertText();
            System.out.println("Checkout Warning : " + warning);

            String imgPath = captureFailureScreenshot("Checkout_Stock_Warning");
            test.fail("Checkout failed due to out-of-stock/availability issue: " + warning,
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Checkout Stock Warning").build());

            cartPage.navigateToCartPage();
            int removedCount = cartPage.removeUnavailableItemsFromCart();
            System.out.println("Removed unavailable (***) item(s) from cart : " + removedCount);

            if (cartPage.getCartItemCount() == 0) {
                driver.get("https://tutorialsninja.com/demo/index.php?route=product/product&product_id=28");
                driver.findElement(By.id("button-cart")).click();
                cartPage.navigateToCartPage();
            }

            try {
                cartPage.clickCheckout();
            } catch (Exception ex) {
                driver.get("https://tutorialsninja.com/demo/index.php?route=checkout/checkout");
            }
        }

        if (!checkoutPage.isOnCheckoutPage()) {
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after Checkout attempt : " + currentUrl);
            String imgPath = captureFailureScreenshot("Checkout_Navigation_Failed");
            test.fail("Did not reach Checkout page. Current URL: " + currentUrl,
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Checkout Navigation Failed").build());
            return;
        }

        System.out.println("Checkout URL : " + driver.getCurrentUrl());
        test.pass("Navigated to Checkout page successfully.");

        checkoutPage.printOrderTotals();

        checkoutPage.fillBillingDetailsIfRequired(
                "Test", "User", "123 MG Road", "Kochi", "682001", "India", "Kerala");
        checkoutPage.completeCheckoutSteps();

        String finalHeading = checkoutPage.getHeadingOrTitle();
        System.out.println("Checkout Heading / Status : " + finalHeading);

        if (finalHeading.toLowerCase().contains("placed")
                || finalHeading.toLowerCase().contains("success")
                || driver.getCurrentUrl().contains("checkout/success")) {
            test.pass("Order placed successfully: " + finalHeading);
        } else {
            String imgPath = captureFailureScreenshot("Checkout_Order_Step_Screenshot");
            test.fail("Checkout stopped at step: " + finalHeading,
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Checkout Step").build());
        }
    }
}