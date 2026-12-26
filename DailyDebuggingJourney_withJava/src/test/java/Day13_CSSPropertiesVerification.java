import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day13_CSSPropertiesVerification {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the DemoQA Buttons page
        driver.get("https://demoqa.com/buttons");

        // 3. Locate the "Click Me" button (exact text match to avoid Double Click / Right Click buttons)
        WebElement clickMeButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Click Me']"))
        );

        // 4. Print CSS values BEFORE hovering
        System.out.println("--- BEFORE HOVER ---");
        System.out.println("Background Color: " + clickMeButton.getCssValue("background-color"));
        System.out.println("Font Size:        " + clickMeButton.getCssValue("font-size"));
        System.out.println("Text Color:       " + clickMeButton.getCssValue("color"));

        // 5. Hover over the button using Actions
        Actions actions = new Actions(driver);
        actions.moveToElement(clickMeButton).perform();

        // 6. Print CSS values AFTER hovering
        System.out.println("\n--- AFTER HOVER ---");
        System.out.println("Background Color: " + clickMeButton.getCssValue("background-color"));
        System.out.println("Font Size:        " + clickMeButton.getCssValue("font-size"));
        System.out.println("Text Color:       " + clickMeButton.getCssValue("color"));

        // 7. Verify the button is displayed and enabled
        System.out.println("\n--- BUTTON STATE ---");
        System.out.println("Is Displayed: " + clickMeButton.isDisplayed());
        System.out.println("Is Enabled:   " + clickMeButton.isEnabled());

        // 8. Close the browser
        driver.quit();
    }
}
