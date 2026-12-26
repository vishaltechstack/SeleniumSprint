import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day17_ExplicitWaitDynamicElement {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Dynamic Loading Example 2 page
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

        // 3. Locate and click the "Start" button (do NOT locate #finish before clicking Start)
        driver.findElement(By.cssSelector("#start button")).click();

        // 4. Wait until the dynamically rendered element is visible in the DOM
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement finishElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4"))
        );

        // 5. Capture the text and verify it matches "Hello World!"
        String actualText = finishElement.getText();
        System.out.println("Loaded Text: " + actualText);
        System.out.println("Text Matches Expected: " + actualText.equals("Hello World!"));

        // 6. Close the browser session
        driver.quit();
    }
}