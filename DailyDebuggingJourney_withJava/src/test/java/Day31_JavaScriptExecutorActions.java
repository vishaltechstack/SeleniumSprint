import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day31_JavaScriptExecutorActions {
    public static void main(String[] args) {
        // Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // Navigate to the target URL
        driver.get("https://the-internet.herokuapp.com/large");

        // 1. Cast WebDriver to JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 2. Scroll to the bottom of the page
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        // 3. Locate an element in the middle of the page and scroll it into view
        WebElement middleElement = driver.findElement(By.id("sibling-25.1"));
        js.executeScript("arguments[0].scrollIntoView(true);", middleElement);
        System.out.println("Scrolled to element: " + middleElement.getText());

        // 4. Trigger a click on the element using JavaScript
        js.executeScript("arguments[0].click();", middleElement);
        System.out.println("JavaScript click triggered on: " + middleElement.getAttribute("id"));

        // Close the browser session
        driver.quit();
    }
}