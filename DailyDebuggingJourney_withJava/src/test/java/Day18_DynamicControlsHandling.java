import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day18_DynamicControlsHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the Dynamic Controls page
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // 3. Click the "Enable" button
        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        // 4. Wait until the text input field becomes clickable
        WebElement textInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='text']"))
        );

        // 5. Type "Selenium Ready!" into the enabled input field
        textInput.sendKeys("Selenium Ready!");

        // 6. Print confirmation and the entered value
        String confirmationMessage = driver.findElement(By.id("message")).getText();
        System.out.println("Status Message: " + confirmationMessage);
        System.out.println("Entered Text: " + textInput.getAttribute("value"));

        // 7. Close the browser session
        driver.quit();
    }
}