package pagepkg1;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
		import org.openqa.selenium.support.FindBy;
		import org.openqa.selenium.support.PageFactory;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;

		public class HomePage {
		    WebDriver driver;
		    WebDriverWait wait;

		    // Locators using PageFactory (@FindBy)
		    @FindBy(xpath = "//div[@id='logo']//a")
		    public WebElement siteLogo;

		    @FindBy(name = "search")
		    public WebElement searchBox;

		    @FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
		    public WebElement searchButton;

		    @FindBy(xpath = "//button[@class='btn btn-link dropdown-toggle']")
		    public WebElement currencyDropdown;

		    @FindBy(xpath = "//button[@name='EUR']")
		    public WebElement euroCurrencyOption;

		    @FindBy(xpath = "//strong")
		    public WebElement currentCurrencySymbol;

		    @FindBy(xpath = "//span[text()='My Account']")
		    public WebElement myAccountMenu;

		    @FindBy(xpath = "//a[@id='wishlist-total']")
		    public WebElement wishListLink;

		    @FindBy(xpath = "//span[text()='Shopping Cart']")
		    public WebElement shoppingCartLink;

		    @FindBy(xpath = "//span[text()='Checkout']")
		    public WebElement checkoutLink;

		    // Constructor
		    public HomePage(WebDriver driver) {
		        this.driver = driver;
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        PageFactory.initElements(driver, this);
		    }

		    // Page Actions with Explicit Wait
		    public boolean isLogoDisplayed() {
		        wait.until(ExpectedConditions.visibilityOf(siteLogo));
		        return siteLogo.isDisplayed();
		    }

		    public void enterSearchProduct(String productName) {
		        wait.until(ExpectedConditions.visibilityOf(searchBox));
		        searchBox.clear();
		        searchBox.sendKeys(productName);
		        searchButton.click();
		    }

		    public void selectEuroCurrency() {
		        wait.until(ExpectedConditions.elementToBeClickable(currencyDropdown)).click();
		        wait.until(ExpectedConditions.elementToBeClickable(euroCurrencyOption)).click();
		    }

		    public String getCurrentCurrencySymbolText() {
		        wait.until(ExpectedConditions.visibilityOf(currentCurrencySymbol));
		        return currentCurrencySymbol.getText();
		    }

		    public boolean isMyAccountMenuDisplayed() {
		        wait.until(ExpectedConditions.visibilityOf(myAccountMenu));
		        return myAccountMenu.isDisplayed();
		    }

		    public boolean isWishListDisplayed() {
		        wait.until(ExpectedConditions.visibilityOf(wishListLink));
		        return wishListLink.isDisplayed();
		    }

		    public boolean isShoppingCartDisplayed() {
		        wait.until(ExpectedConditions.visibilityOf(shoppingCartLink));
		        return shoppingCartLink.isDisplayed();
		    }

		    public boolean isCheckoutDisplayed() {
		        wait.until(ExpectedConditions.visibilityOf(checkoutLink));
		        return checkoutLink.isDisplayed();
		    }}