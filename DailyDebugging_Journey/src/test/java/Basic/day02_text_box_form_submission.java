package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class day02_text_box_form_submission {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://demoqa.com/text-box");

        // Fill out the form fields
        driver.findElement(By.id("userName")).sendKeys("John Doe");

        driver.findElement(By.id("userEmail")).sendKeys("johnDoe@gmail.com");

        driver.findElement(By.id("currentAddress")).sendKeys("123 Main St, Anytown, USA");

        driver.findElement(By.id("permanentAddress")).sendKeys("456 Elm St, Othertown, USA");

        driver.findElement(By.id("submit")).click();    // Submit the form

        Thread.sleep(2000);
        driver.quit();
    }
}
