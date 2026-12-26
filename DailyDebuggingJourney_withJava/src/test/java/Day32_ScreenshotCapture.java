import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class Day32_ScreenshotCapture {
    public static void main(String[] args) throws IOException {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to SauceDemo
        driver.get("https://www.saucedemo.com/");

        // 3. Capture full viewport screenshot using TakesScreenshot
        File fullPageSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path fullPageDest = Path.of("full_page_screenshot.png");
        Files.copy(fullPageSrc.toPath(), fullPageDest, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Full page screenshot saved to: " + fullPageDest.toAbsolutePath());

        // 4. Locate the Login button WebElement and capture element-specific screenshot
        WebElement loginBtn = driver.findElement(By.id("login-button"));
        File elementSrc = loginBtn.getScreenshotAs(OutputType.FILE);
        Path elementDest = Path.of("login_button_screenshot.png");
        Files.copy(elementSrc.toPath(), elementDest, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Element screenshot saved to: " + elementDest.toAbsolutePath());

        // 5. Close the browser session
        driver.quit();
    }
}