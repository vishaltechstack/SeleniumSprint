import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;

public class Day46_StudentFormAutomation {
    public static void main(String[] args) throws IOException {
        File tempUpload = File.createTempFile("student_photo_", ".txt");
        Files.writeString(tempUpload.toPath(), "QA Registration Upload");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Navigate to DemoQA Practice Form
        driver.get("https://demoqa.com/automation-practice-form");

        // 2. Basic text fields, gender, mobile, and date of birth
        driver.findElement(By.id("firstName")).sendKeys("Vishal");
        driver.findElement(By.id("lastName")).sendKeys("Sharma");
        driver.findElement(By.id("userEmail")).sendKeys("vishal.qa@example.com");
        js.executeScript("arguments[0].click();", driver.findElement(By.cssSelector("label[for='gender-radio-1']")));
        driver.findElement(By.id("userNumber")).sendKeys("9876543210");

        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
        dob.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        dob.sendKeys("26 Dec 2002");
        dob.sendKeys(Keys.ENTER);

        // 3. Subjects auto-complete, hobbies, file upload, and address
        WebElement subjects = driver.findElement(By.id("subjectsInput"));
        subjects.sendKeys("Computer Science");
        subjects.sendKeys(Keys.ENTER);

        js.executeScript("arguments[0].click();", driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")));
        driver.findElement(By.id("uploadPicture")).sendKeys(tempUpload.getAbsolutePath());
        driver.findElement(By.id("currentAddress")).sendKeys("Sector 62, Noida, UP");

        // 4. Cascading State -> City dropdowns
        WebElement stateInput = driver.findElement(By.id("react-select-3-input"));
        stateInput.sendKeys("NCR");
        stateInput.sendKeys(Keys.ENTER);

        WebElement cityInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("react-select-4-input")));
        cityInput.sendKeys("Noida");
        cityInput.sendKeys(Keys.ENTER);

        // 5. Submit form using JS click to bypass floating banners/ads
        WebElement submitBtn = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].click();", submitBtn);

        // 6. Parse and print confirmation modal table
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
        List<WebElement> rows = driver.findElements(By.cssSelector(".table-responsive tbody tr"));
        for (WebElement row : rows) {
            System.out.println(row.getText().replace("\n", " : "));
        }

        driver.quit();
        tempUpload.delete();
    }
}