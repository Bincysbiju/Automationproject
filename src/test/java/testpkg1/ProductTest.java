package testpkg1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import basepkg1.ReporterClas1;
import basepkg1.base;
import pagepkg1.ProductPage;

public class ProductTest extends base {
    ProductPage productPage;

    private String captureFailureScreenshot(String screenshotName) throws IOException {
        ReporterClas1.screenshotmethodString(driver, screenshotName);
        return "../screenshot/" + screenshotName + ".png";
    }

    @BeforeMethod
    public void setupHomePage() {
        driver.get("https://tutorialsninja.com/demo/");
        productPage = new ProductPage(driver);
    }

    @Test(priority = 1)
    public void verifyAllCategoriesProductsDetails() throws IOException {
        test = extent.createTest("All Categories - Fetch & Verify Product Details");

        List<String> categoryUrls = productPage.getAllTopCategoryUrls();
        List<String> allProductUrls = new ArrayList<>();

        for (String catUrl : categoryUrls) {
            productPage.openCategoryAndShowAll(catUrl);
            productPage = new ProductPage(driver);

            List<String> catProducts = productPage.getAllProductUrls();
            for (String pUrl : catProducts) {
                if (!allProductUrls.contains(pUrl)) {
                    allProductUrls.add(pUrl);
                }
            }
        }

        if (allProductUrls.isEmpty()) {
            String imgPath = captureFailureScreenshot("No_Products_In_Categories");
            test.fail("No products found across categories.",
                    MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "No Products Found").build());
            Assert.fail("No products found across categories.");
        }

        int fetchedCount = 0;

        for (int i = 0; i < allProductUrls.size(); i++) {
            String url = allProductUrls.get(i);
            driver.get(url);
            productPage = new ProductPage(driver);

            if (productPage.isProductTitleDisplayed()) {
                String title = productPage.getProductTitleText();
                String price = productPage.getProductPriceText();
                String exTax = productPage.getProductExTaxText();
                List<String> meta = productPage.getProductMetaList();

                System.out.println("--- Product " + (i + 1) + " Details ---");
                System.out.println("Title    : " + title);
                System.out.println("Price    : " + price);
                System.out.println("Ex Tax   : " + exTax);
                System.out.println("Meta     : " + meta);
                System.out.println("-----------------------------");

                fetchedCount++;
            } else {
                String screenshotName = "Product_Title_Missing_" + (i + 1);
                String imgPath = captureFailureScreenshot(screenshotName);

                test.fail("Product page title not displayed for URL: " + url,
                        MediaEntityBuilder.createScreenCaptureFromPath(imgPath, "Product Title Missing").build());
            }
        }

        System.out.println("Total Products Fetched: " + fetchedCount + " out of " + allProductUrls.size());

        if (fetchedCount == 0) {
            Assert.fail("No product details could be fetched.");
        }

        test.pass("Fetched details for " + fetchedCount + " product(s) across all categories.");
    }
}