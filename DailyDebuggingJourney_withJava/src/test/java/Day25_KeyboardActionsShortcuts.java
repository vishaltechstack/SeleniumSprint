import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day25_KeyboardActionsShortcuts {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the DemoQA Text Box page
        driver.get("https://demoqa.com/text-box");

        // 3. Locate Current Address and Permanent Address fields
        WebElement currentAddress = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("currentAddress"))
        );
        WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));

        // 4. Type an address into the Current Address box
        currentAddress.sendKeys("Sector 62, Noida, Uttar Pradesh");

        // 5. Select all (CTRL + A) and copy (CTRL + C) using Keys.chord()
        currentAddress.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        currentAddress.sendKeys(Keys.chord(Keys.CONTROL, "c"));

        // 6. Click the Permanent Address box and paste (CTRL + V)
        permanentAddress.click();
        permanentAddress.sendKeys(Keys.chord(Keys.CONTROL, "v"));

        // 7. Read both values and verify they hold identical text
        String currentText = currentAddress.getAttribute("value");
        String permanentText = permanentAddress.getAttribute("value");

        System.out.println("Current Address: " + currentText);
        System.out.println("Permanent Address: " + permanentText);
        System.out.println("Both Fields Match: " + currentText.equals(permanentText));

        // Java built-in assertion (enable with -ea VM flag)
        assert currentText.equals(permanentText) : "Address fields do not match!";

        // 8. Close the browser session
        driver.quit();
    }
}