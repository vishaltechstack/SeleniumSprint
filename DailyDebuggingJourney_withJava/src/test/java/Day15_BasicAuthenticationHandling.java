import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day15_BasicAuthenticationHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Pass credentials directly inside the URL to bypass the Basic Auth dialog
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");

        // 3. Locate the confirmation paragraph and verify "Congratulations!" appears
        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.example p"))
        );
        String actualText = message.getText();

        System.out.println("Page Message: " + actualText);
        System.out.println("Contains 'Congratulations!': " + actualText.contains("Congratulations!"));

        // 4. Close the browser session
        driver.quit();
    }
}