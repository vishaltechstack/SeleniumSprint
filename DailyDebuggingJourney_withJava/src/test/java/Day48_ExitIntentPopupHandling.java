import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day48_ExitIntentPopupHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Navigate to Exit Intent page
        driver.get("https://the-internet.herokuapp.com/exit_intent");

        // 2. Dispatch a synthetic mouseleave event above the top viewport edge
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "document.documentElement.dispatchEvent(" +
                        "new MouseEvent('mouseleave', { bubbles: true, cancelable: true, clientY: -10 })" +
                        ");"
        );

        // 3. Wait for modal to appear, print its title, and click Close
        WebElement modalTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-title h3"))
        );
        System.out.println("Modal Triggered: " + modalTitle.getText());

        driver.findElement(By.cssSelector(".modal-footer p")).click();
        driver.quit();
    }
}