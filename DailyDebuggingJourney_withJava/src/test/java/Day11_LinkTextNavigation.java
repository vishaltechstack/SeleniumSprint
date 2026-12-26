import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day11_LinkTextNavigation {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the Status Codes page
        driver.get("https://the-internet.herokuapp.com/status_codes");

        // 3. Click "200" using By.linkText
        WebElement link200 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("200")));
        link200.click();

        // 4. Verify the paragraph text for 200 status code
        WebElement paragraph200 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.example p")));
        String text200 = paragraph200.getText();
        System.out.println("200 Page Text: " + text200);
        System.out.println("Contains '200 status code': " + text200.contains("200 status code"));

        // 5. Click "here" using By.partialLinkText to return
        wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("here"))).click();

        // 6. Repeat for "404" using By.linkText
        WebElement link404 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("404")));
        link404.click();

        // 7. Verify the paragraph text for 404 status code
        WebElement paragraph404 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.example p")));
        String text404 = paragraph404.getText();
        System.out.println("404 Page Text: " + text404);
        System.out.println("Contains '404 status code': " + text404.contains("404 status code"));

        // 8. Return to the main status codes page using By.partialLinkText
        wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("here"))).click();

        // 9. Close the browser session
        driver.quit();
    }
}