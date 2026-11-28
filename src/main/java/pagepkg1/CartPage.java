package pagepkg1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public static class CartAddStatus {
        public final String productName;
        public final String url;
        public final boolean added;

        public CartAddStatus(String productName, String url, boolean added) {
            this.productName = productName;
            this.url = url;
            this.added = added;
        }
    }

    @FindBy(xpath = "//div[@id='top-links']//a[contains(@href,'checkout/cart')]")
    public WebElement topShoppingCartLink;

    @FindBy(xpath = "//div[@id='cart']/button")
    public WebElement cartDropdownButton;

    @FindBy(xpath = "//div[@id='cart']//p[contains(@class,'text-right')]/a[1]")
    public WebElement viewCartLinkInDropdown;

    @FindBy(xpath = "//div[@id='content']//form//table[contains(@class,'table-bordered')]/tbody/tr")
    public List<WebElement> cartRows;

    @FindBy(xpath = "//div[@id='content']//form//table[contains(@class,'table-bordered')]/tbody/tr/td[2]/a")
    public List<WebElement> cartProductNames;

    @FindBy(xpath = "//div[@id='content']//form//table[contains(@class,'table-bordered')]/tbody/tr/td[4]//input")
    public List<WebElement> cartQuantityInputs;

    @FindBy(xpath = "//div[@id='content']//form//table[contains(@class,'table-bordered')]/tbody/tr/td[4]//button[@type='submit']")
    public List<WebElement> cartUpdateButtons;

    @FindBy(xpath = "//div[contains(@class,'alert')]")
    public WebElement alertBanner;

    @FindBy(xpath = "//a[contains(@class,'btn-primary') and contains(@href,'checkout/checkout')]")
    public WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public List<CartAddStatus> addAllCategoryProductsToCart() {
        driver.get("https://tutorialsninja.com/demo/");
        ProductPage productPage = new ProductPage(driver);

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

        List<CartAddStatus> statuses = new ArrayList<>();

        for (int i = 0; i < allProductUrls.size(); i++) {
            String url = allProductUrls.get(i);
            driver.get(url);
            productPage = new ProductPage(driver);

            String name = "Product_" + (i + 1);
            try {
                if (productPage.isProductTitleDisplayed()) {
                    name = productPage.getProductTitleText();
                }
            } catch (Exception ignored) {
            }

            productPage.setQuantity("1");
            productPage.clickAddToCart();
            boolean added = productPage.isSuccessMessageDisplayed();
            statuses.add(new CartAddStatus(name, url, added));
        }

        return statuses;
    }

    public void navigateToCartPage() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(topShoppingCartLink)).click();
        } catch (Exception e) {
            wait.until(ExpectedConditions.elementToBeClickable(cartDropdownButton)).click();
            wait.until(ExpectedConditions.elementToBeClickable(viewCartLinkInDropdown)).click();
        }
    }

    public boolean isOnCartPage() {
        try {
            wait.until(ExpectedConditions.urlContains("checkout/cart"));
            return driver.getCurrentUrl().contains("checkout/cart");
        } catch (Exception e) {
            return false;
        }
    }

    public int getCartItemCount() {
        try {
            return cartRows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public List<String> getCartProductNamesList() {
        List<String> names = new ArrayList<>();
        try {
            for (WebElement item : cartProductNames) {
                names.add(item.getText().trim());
            }
        } catch (Exception ignored) {
        }
        return names;
    }

    public void updateFirstItemQuantity(String newQty) {
        if (cartQuantityInputs != null && !cartQuantityInputs.isEmpty()
                && cartUpdateButtons != null && !cartUpdateButtons.isEmpty()) {
            WebElement qtyBox = cartQuantityInputs.get(0);
            qtyBox.clear();
            qtyBox.sendKeys(newQty);
            cartUpdateButtons.get(0).click();
        }
    }

    public int removeUnavailableItemsFromCart() {
        int removedCount = 0;
        boolean keepChecking = true;

        while (keepChecking) {
            keepChecking = false;
            List<WebElement> rows = driver.findElements(
                    By.xpath("//div[@id='content']//form//table[contains(@class,'table-bordered')]/tbody/tr"));

            for (WebElement row : rows) {
                if (row.getText().contains("***")) {
                    try {
                        WebElement removeBtn = row.findElement(
                                By.xpath(".//button[@data-original-title='Remove' or contains(@onclick,'cart.remove')]"));
                        removeBtn.click();
                        removedCount++;
                        Thread.sleep(600);
                        keepChecking = true;
                        break;
                    } catch (Exception ignored) {
                    }
                }
            }
        }
        return removedCount;
    }

    public String getAlertText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(alertBanner));
            return alertBanner.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public void clickCheckout() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        btn.click();
    }
}