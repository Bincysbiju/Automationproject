package pagepkg1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @FindBy(xpath = "//div[@id='content']//h1")
    public WebElement pageHeading;

    @FindBy(xpath = "//div[contains(@class,'alert-danger') or contains(@class,'alert-warning')]")
    public WebElement warningAlert;

    @FindBy(xpath = "//div[@id='content']//table[last()]//tr")
    public List<WebElement> totalRows;

    @FindBy(id = "input-payment-firstname")
    public WebElement billingFirstName;

    @FindBy(id = "input-payment-lastname")
    public WebElement billingLastName;

    @FindBy(id = "input-payment-address-1")
    public WebElement billingAddress1;

    @FindBy(id = "input-payment-city")
    public WebElement billingCity;

    @FindBy(id = "input-payment-postcode")
    public WebElement billingPostcode;

    @FindBy(id = "input-payment-country")
    public WebElement billingCountry;

    @FindBy(id = "input-payment-zone")
    public WebElement billingZone;

    @FindBy(id = "button-payment-address")
    public WebElement continueBillingBtn;

    @FindBy(id = "button-shipping-address")
    public WebElement continueShippingAddressBtn;

    @FindBy(id = "button-shipping-method")
    public WebElement continueShippingMethodBtn;

    @FindBy(name = "agree")
    public WebElement termsCheckbox;

    @FindBy(id = "button-payment-method")
    public WebElement continuePaymentMethodBtn;

    @FindBy(id = "button-confirm")
    public WebElement confirmOrderBtn;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    private void safeClick(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", element);
        }
    }

    public boolean hasWarningAlert() {
        try {
            return warningAlert.isDisplayed() && !warningAlert.getText().trim().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public String getWarningAlertText() {
        try {
            return warningAlert.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isOnCheckoutPage() {
        try {
            wait.until(ExpectedConditions.urlContains("checkout/checkout"));
            return driver.getCurrentUrl().contains("checkout/checkout");
        } catch (Exception e) {
            return false;
        }
    }

    public void printOrderTotals() {
        System.out.println("--- Checkout / Order Totals ---");
        try {
            for (WebElement row : totalRows) {
                String text = row.getText().replace("\n", " : ").trim();
                if (!text.isEmpty()) {
                    System.out.println(text);
                }
            }
        } catch (Exception ignored) {
        }
        System.out.println("-------------------------------");
    }

    public void fillBillingDetailsIfRequired(String firstName, String lastName, String address,
            String city, String postcode, String country, String state) {
        try {
            if (billingFirstName.isDisplayed()) {
                billingFirstName.clear();
                billingFirstName.sendKeys(firstName);

                billingLastName.clear();
                billingLastName.sendKeys(lastName);

                billingAddress1.clear();
                billingAddress1.sendKeys(address);

                billingCity.clear();
                billingCity.sendKeys(city);

                billingPostcode.clear();
                billingPostcode.sendKeys(postcode);

                new Select(billingCountry).selectByVisibleText(country);
                Thread.sleep(500);
                new Select(billingZone).selectByVisibleText(state);
            }
        } catch (Exception ignored) {
        }
    }

    public void completeCheckoutSteps() {
        try {
            if (continueBillingBtn.isDisplayed()) {
                safeClick(continueBillingBtn);
            }
        } catch (Exception ignored) {
        }

        try {
            if (continueShippingAddressBtn.isDisplayed()) {
                safeClick(continueShippingAddressBtn);
            }
        } catch (Exception ignored) {
        }

        try {
            if (continueShippingMethodBtn.isDisplayed()) {
                safeClick(continueShippingMethodBtn);
            }
        } catch (Exception ignored) {
        }

        try {
            if (!termsCheckbox.isSelected()) {
                safeClick(termsCheckbox);
            }
            safeClick(continuePaymentMethodBtn);
        } catch (Exception ignored) {
        }

        try {
            safeClick(confirmOrderBtn);
        } catch (Exception ignored) {
        }
    }

    public String getHeadingOrTitle() {
        try {
            return pageHeading.getText().trim();
        } catch (Exception e) {
            return driver.getTitle();
        }
    }
}