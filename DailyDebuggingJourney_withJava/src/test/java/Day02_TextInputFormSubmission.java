import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day02_TextInputFormSubmission {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://demoqa.com/text-box");

        // Fill out the form fields
        driver.findElement(By.id("userName")).sendKeys("John Doe");

        driver.findElement(By.id("userEmail")).sendKeys("johnDoe@gmail.com");

        driver.findElement(By.id("currentAddress")).sendKeys("123 Main St, Anytown, USA");

        driver.findElement(By.id("permanentAddress")).sendKeys("456 Elm St, Othertown, USA");

        WebElement submitBtn = driver.findElement(By.id("submit"));    // Submit the form
        submitBtn.click();

        WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output")));
        System.out.println(output.getText());

        Thread.sleep(2000);
        driver.quit();
    }
}
