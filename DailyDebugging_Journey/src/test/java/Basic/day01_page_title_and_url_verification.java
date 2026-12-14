package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class day01_page_title_and_url_verification {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();     // Initialize the EdgeDriver
        driver.manage().window().maximize();     // Maximize the browser window
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));         // Set implicit wait time of 15 seconds

        driver.get("https://the-internet.herokuapp.com/");              // Navigate to the specified URL
        System.out.println("Page Title: " + driver.getTitle());             // Print the page title
        System.out.println("Page Assert: " + driver.getCurrentUrl());       // Print the current URL

        WebElement ABTestingLink = driver.findElement(By.linkText("A/B Testing"));        // Find the link element with the text "A/B Testing"
        ABTestingLink.click();                    // Click on the "A/B Testing" link
        Thread.sleep(1000);

        driver.navigate().back();                 // Navigate back to the previous page
        Thread.sleep(1000);

        driver.navigate().forward();              // Navigate forward to the next page
        Thread.sleep(1000);

        driver.navigate().refresh();              // Refresh the current page
        Thread.sleep(1000);

        Thread.sleep(2000);                // Wait for 2 seconds before closing the browser
        driver.quit();                            // Close the browser
    }
}