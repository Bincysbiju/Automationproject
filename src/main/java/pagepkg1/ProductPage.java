package pagepkg1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    // Listing page product links
    @FindBy(xpath = "//div[contains(@class,'product-layout')]//h4/a | //div[@class='product-thumb']//h4/a")
    public List<WebElement> listingProductLinks;

    // Single Product Detail Page fields
    @FindBy(xpath = "//div[@id='content']//h1")
    public WebElement productTitle;

    @FindBy(xpath = "//div[@id='content']//ul[@class='list-unstyled'][2]/li[1]/h2")
    public WebElement productPrice;

    @FindBy(xpath = "//div[@id='content']//ul[@class='list-unstyled'][2]/li[2]")
    public WebElement productExTax;

    @FindBy(xpath = "//div[@id='content']//ul[@class='list-unstyled'][1]/li")
    public List<WebElement> productMetaDetails;

    // Quantity input box
    @FindBy(xpath = "//input[@id='input-quantity']")
    public WebElement quantityInput;

    // Add to Cart Button
    @FindBy(xpath = "//button[@id='button-cart']")
    public WebElement addToCartButton;

    // Success Alert after Add to Cart
    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    public WebElement addToCartSuccessAlert;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        PageFactory.initElements(driver, this);
    }

    public List<String> getAllTopCategoryUrls() {
        Set<String> uniqueCategoryUrls = new LinkedHashSet<>();
        try {
            List<WebElement> navLinks = driver.findElements(
                    By.xpath("//nav[@id='menu']//ul[contains(@class,'navbar-nav')]/li/a"));
            for (WebElement cat : navLinks) {
                String href = cat.getAttribute("href");
                if (href != null && !href.trim().isEmpty() && !href.contains("javascript") && !href.endsWith("#")) {
                    uniqueCategoryUrls.add(href.trim());
                }
            }
        } catch (Exception e) {
            System.out.println("Error while collecting top category URLs: " + e.getMessage());
        }
        return new ArrayList<>(uniqueCategoryUrls);
    }

    public void openCategoryAndShowAll(String categoryUrl) {
        driver.get(categoryUrl);
        try {
            List<WebElement> showAllLinks = driver.findElements(
                    By.xpath("//a[contains(@class,'see-all') and contains(text(),'Show All')] | //a[contains(text(),'Show All')]"));
            for (WebElement showAll : showAllLinks) {
                String showAllHref = showAll.getAttribute("href");
                if (showAllHref != null && !showAllHref.trim().isEmpty() && !showAllHref.endsWith("#")) {
                    if (!showAllHref.equals(driver.getCurrentUrl())) {
                        driver.get(showAllHref.trim());
                        break;
                    }
                }
            }
        } catch (Exception e) {
            // Stay on current category page if no "Show All" link exists
        }
    }

    public List<String> getAllProductUrls() {
        List<String> urls = new ArrayList<>();
        if (listingProductLinks != null) {
            for (WebElement link : listingProductLinks) {
                String href = link.getAttribute("href");
                if (href != null && !href.isEmpty() && !urls.contains(href)) {
                    urls.add(href);
                }
            }
        }
        return urls;
    }

    public boolean isProductTitleDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(productTitle));
            return productTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductTitleText() {
        try {
            return productTitle.getText();
        } catch (Exception e) {
            return "N/A";
        }
    }

    public String getProductPriceText() {
        try {
            return productPrice.getText();
        } catch (Exception e) {
            return "N/A";
        }
    }

    public String getProductExTaxText() {
        try {
            return productExTax.getText();
        } catch (Exception e) {
            return "N/A";
        }
    }

    public List<String> getProductMetaList() {
        List<String> details = new ArrayList<>();
        try {
            for (WebElement item : productMetaDetails) {
                details.add(item.getText());
            }
        } catch (Exception e) {
            // ignore if not present
        }
        return details;
    }

    public void setQuantity(String qty) {
        try {
            quantityInput.clear();
            quantityInput.sendKeys(qty);
        } catch (Exception e) {
            // ignore if quantity field not present
        }
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(addToCartSuccessAlert));
            return addToCartSuccessAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}