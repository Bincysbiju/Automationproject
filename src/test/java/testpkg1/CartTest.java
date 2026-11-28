package testpkg1;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import basepkg1.ReporterClas1;
import basepkg1.base;
import pagepkg1.CartPage;
import pagepkg1.CartPage.CartAddStatus;

public class CartTest extends base {
    CartPage cartPage;

    private String captureFailureScreenshot(String screenshotName) throws IOException {
        ReporterClas1.screenshotmethodString(driver, screenshotName);
        return "../screenshot/" + screenshotName + ".png";
    }

    @Test(priority = 2)
    public void verifyShoppingCartFunctionality() throws IOException {
        test = extent.createTest("Shopping Cart - Add to Cart, Navigation & Quantity Update");
        cartPage = new CartPage(driver);

        List<CartAddStatus> statuses = cartPage.addAllCategoryProductsToCart();

        int addedCount = 0;
        int failedCount = 0;

        for (int i = 0; i < statuses.size(); i++) {
            CartAddStatus item = statuses.get(i);
            if (item.added) {
                addedCount++;
                System.out.println("Added to cart : " + item.productName);
                test.pass("Added to cart: " + item.productName);
            } else {
                failedCount++;
                System.out.println("Not added to cart : " + item.productName + " (" + item.url + ")");
                driver.get(item.url);
                String safeName = item.productName.replaceAll("[^a-zA-Z0-9_-]", "_");
                String screenshotName = "AddToCart_Failed_" + (i + 1) + "_" + safeName;
                String imgPath = captureFailureScreenshot(screenshotName);

                test.fail("Not added to cart: " + item.productName,
                        MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Failed - " + item.productName).build());
            }
        }

        System.out.println("Total Added : " + addedCount + " | Total Not Added : " + failedCount);

        cartPage.navigateToCartPage();

        if (!cartPage.isOnCartPage()) {
            String imgPath = captureFailureScreenshot("Cart_Navigation_Failed");
            test.fail("Failed to navigate to Shopping Cart page.",
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Cart Navigation Failed").build());
            Assert.fail("Failed to navigate to Shopping Cart page.");
        }

        int itemCount = cartPage.getCartItemCount();
        System.out.println("Cart Items Count : " + itemCount);
        System.out.println("Cart Products    : " + cartPage.getCartProductNamesList());

        if (itemCount == 0) {
            String imgPath = captureFailureScreenshot("Cart_Empty");
            test.fail("Shopping cart is empty.",
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Cart Empty").build());
            Assert.fail("Shopping cart is empty.");
        }

        test.pass("Navigated to Shopping Cart with " + itemCount + " item(s).");

        cartPage.updateFirstItemQuantity("2");
        String alertText = cartPage.getAlertText();
        System.out.println("Quantity Update Alert : " + alertText);

        if (alertText.toLowerCase().contains("modified")) {
            test.pass("First item quantity updated successfully.");
        } else {
            String imgPath = captureFailureScreenshot("Cart_Quantity_Update_Failed");
            test.fail("Quantity update alert not displayed properly.",
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Quantity Update Failed").build());
            Assert.fail("Quantity update alert not displayed properly.");
        }
    }
}