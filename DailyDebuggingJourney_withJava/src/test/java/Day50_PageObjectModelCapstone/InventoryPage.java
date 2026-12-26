package Day50_PageObjectModelCapstone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Private locators
    private final By pageTitle = By.cssSelector("span.title");
    private final By sortDropdown = By.cssSelector("select.product_sort_container");
    private final By addFirstProductButton = By.cssSelector(".inventory_item:first-of-type button");
    private final By cartBadge = By.cssSelector("span.shopping_cart_badge");
    private final By cartIcon = By.cssSelector("a.shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public InventoryPage sortProductsBy(String visibleText) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(dropdown).selectByVisibleText(visibleText);
        return this;
    }

    public InventoryPage addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addFirstProductButton)).click();
        return this;
    }

    public String getCartItemCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public CartPage goToCart() {
        driver.findElement(cartIcon).click();
        return new CartPage(driver);
    }
}