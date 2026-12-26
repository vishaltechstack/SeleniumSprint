import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day16_ExplicitWaitHiddenElement {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Dynamic Loading (Example 1) page
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        // 3. Click the Start button
        driver.findElement(By.cssSelector("#start button")).click();

        // 4. Initialize WebDriverWait with a 10-second timeout
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 5. Wait for the hidden finish text element to become visible
        WebElement finishElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("finish"))
        );

        // 6. Fetch and verify the text
        String actualText = finishElement.getText();
        String expectedText = "Hello World!";
        System.out.println("Extracted Text: " + actualText);
        System.out.println("Text Matches Expected: " + actualText.equals(expectedText));

        // 7. Close the browser session
        driver.quit();
    }
}