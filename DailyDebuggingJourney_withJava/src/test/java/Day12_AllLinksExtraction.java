import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Day12_AllLinksExtraction {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to SauceDemo and log in
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Wait until the inventory page loads
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        // 3. Find all elements with the tag name "a"
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // 4. Print the total count of elements found
        System.out.println("Total number of links: " + links.size());
        System.out.println("--------------------------------------------------");

        // 5. Loop through the list and print the href attribute and visible text of each link
        for (WebElement link : links) {
            String href = link.getAttribute("href");
            String text = link.getText().trim();
            System.out.println("Text: " + text + " | Href: " + href);
        }

        // 6. Close the browser session
        driver.quit();
    }
}