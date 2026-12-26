import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day20_IFrameHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the iFrame practice page
        driver.get("https://the-internet.herokuapp.com/iframe");

        // 3. Switch focus into the iframe using its ID ("mce_0_ifr")
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("mce_0_ifr"));

        // 4. Locate the <body id="tinymce"> element inside the frame, clear it, and type new text
        WebElement editorBody = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("tinymce"))
        );
        editorBody.click();
        editorBody.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editorBody.sendKeys(Keys.BACK_SPACE);
        editorBody.sendKeys("Hello! I switched into this iFrame using Selenium WebDriver and Java.");

        System.out.println("Text inside iFrame: " + editorBody.getText());

        // 5. Switch back to the main page
        driver.switchTo().defaultContent();

        // 6. Verify focus is back on the main page by reading the heading
        WebElement heading = driver.findElement(By.tagName("h3"));
        System.out.println("Main page heading: " + heading.getText());

        // 7. Close the browser session
        driver.quit();
    }
}