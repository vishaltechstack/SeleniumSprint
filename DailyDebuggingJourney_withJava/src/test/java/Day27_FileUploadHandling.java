import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day27_FileUploadHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the File Upload page
        driver.get("https://the-internet.herokuapp.com/upload");

        // 3. Locate the <input type="file"> element directly (do NOT click it)
        WebElement fileInput = driver.findElement(By.id("file-upload"));

        // 4. Pass the absolute path of your local file using sendKeys()
        String filePath = "D:\\Java Workspace\\JavaWorkbanch\\sample.txt";
        fileInput.sendKeys(filePath);

        // 5. Click the Upload button
        driver.findElement(By.id("file-submit")).click();

        // 6. Wait for the confirmation page and verify the uploaded file name
        WebElement uploadedFileName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
        );
        String actualFileName = uploadedFileName.getText().trim();

        System.out.println("Uploaded File Name: " + actualFileName);
        System.out.println("Matches Expected: " + actualFileName.equals("sample.txt"));

        // 7. Close the browser session
        driver.quit();
    }
}