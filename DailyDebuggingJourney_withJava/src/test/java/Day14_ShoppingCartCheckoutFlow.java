import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day14_ShoppingCartCheckoutFlow {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to SauceDemo
        driver.get("https://www.saucedemo.com/");

        // 3. Log in with standard_user / secret_sauce
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 4. Sort products by "Price (low to high)" using Select class
        WebElement sortDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("select[data-test='product-sort-container']"))
        );
        Select select = new Select(sortDropdown);
        select.selectByVisibleText("Price (low to high)");

        // 5. Click "Add to cart" on the first (cheapest) item
        WebElement firstAddToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".inventory_item:first-of-type button"))
        );
        firstAddToCartBtn.click();

        // 6. Open the cart icon
        driver.findElement(By.className("shopping_cart_link")).click();

        // 7. Click Checkout
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        // 8. Fill in dummy checkout details and click Continue
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys("Vishal");
        driver.findElement(By.id("last-name")).sendKeys("Sharma");
        driver.findElement(By.id("postal-code")).sendKeys("201301");
        driver.findElement(By.id("continue")).click();

        // 9. Click Finish to complete the order
        wait.until(ExpectedConditions.elementToBeClickable(By.id("finish"))).click();

        // 10. Verify the "Thank you for your order!" message
        WebElement confirmationHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("complete-header"))
        );
        String actualMessage = confirmationHeader.getText();
        System.out.println("Confirmation Message: " + actualMessage);
        System.out.println("Order Verified: " + actualMessage.equals("Thank you for your order!"));

        // 11. Close the browser session
        driver.quit();
    }
}