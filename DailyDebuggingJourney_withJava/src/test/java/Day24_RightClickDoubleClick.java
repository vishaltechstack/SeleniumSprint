import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day24_RightClickDoubleClick {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the DemoQA Buttons page
        driver.get("https://demoqa.com/buttons");

        // 3. Initialize the Actions class
        Actions actions = new Actions(driver);

        // 4. Perform Double-Click on the "Double Click Me" button
        WebElement doubleClickBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("doubleClickBtn"))
        );
        actions.doubleClick(doubleClickBtn).perform();

        // 5. Verify the double-click confirmation message
        WebElement doubleClickMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickMessage"))
        );
        String actualDoubleMsg = doubleClickMessage.getText();
        System.out.println("Double-Click Message: " + actualDoubleMsg);
        System.out.println("Double-Click Verified: " + actualDoubleMsg.equals("You have done a double click"));

        // 6. Perform Right-Click (Context Click) on the "Right Click Me" button
        WebElement rightClickBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("rightClickBtn"))
        );
        actions.contextClick(rightClickBtn).perform();

        // 7. Verify the right-click confirmation message
        WebElement rightClickMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("rightClickMessage"))
        );
        String actualRightMsg = rightClickMessage.getText();
        System.out.println("Right-Click Message: " + actualRightMsg);
        System.out.println("Right-Click Verified: " + actualRightMsg.equals("You have done a right click"));

        // 8. Close the browser session
        driver.quit();
    }
}