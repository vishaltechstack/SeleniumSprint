package Day50_PageObjectModelCapstone;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SauceDemoE2ETest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        InventoryPage inventoryPage = loginPage.loginAs("standard_user", "secret_sauce");
        System.out.println("Inventory Page Title: " + inventoryPage.getPageTitle());

        // 2. Sort products and add the cheapest item to cart
        inventoryPage
                .sortProductsBy("Price (low to high)")
                .addFirstProductToCart();
        System.out.println("Cart Badge Count: " + inventoryPage.getCartItemCount());

        // 3. Navigate to Cart and verify item
        CartPage cartPage = inventoryPage.goToCart();
        System.out.println("Item in Cart: " + cartPage.getFirstItemName());

        // 4. Complete Checkout and verify confirmation message
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        String confirmationMessage = checkoutPage
                .enterCustomerDetails("Vishal", "Sharma", "202124")
                .finishOrder()
                .getOrderConfirmationMessage();

        System.out.println("Order Confirmation: " + confirmationMessage);
        System.out.println("Order Passed: " + confirmationMessage.equals("Thank you for your order!"));

        driver.quit();
    }
}