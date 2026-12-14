package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class day04_single_and_multi_checkbox_selection {

    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the DemoQA Radio Button page
        driver.get("https://demoqa.com/radio-button");

        // 3. Locate the label for "Impressive" and click it
        WebElement impressiveLabel = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='impressiveRadio']"))
        );
        impressiveLabel.click();

        // 4. Verify that the confirmation text "You have selected Impressive" appears
        WebElement confirmationText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("p.mt-3"))
        );
        String actualText = confirmationText.getText();
        System.out.println("Confirmation Text: " + actualText);
        System.out.println("Text Matches Expected: " + actualText.equals("You have selected Impressive"));

        // 5. Locate the "No" radio button input element and verify it is disabled
        WebElement noRadioInput = driver.findElement(By.id("noRadio"));
        System.out.println("Is 'No' Radio Enabled: " + noRadioInput.isEnabled());

        // 6. Close the browser session
        driver.quit();
    }
}
