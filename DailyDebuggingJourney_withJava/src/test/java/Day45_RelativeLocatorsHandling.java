import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import java.time.Duration;

public class Day45_RelativeLocatorsHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Open Automation Bookstore
        driver.get("https://automationbookstore.dev/");

        // 2. Locate neighboring reference books
        WebElement testAutomationBook = driver.findElement(
                By.xpath("//h2[text()='Test Automation in the Real World']/ancestor::li")
        );
        WebElement agileTestingBook = driver.findElement(
                By.xpath("//h2[text()='Agile Testing']/ancestor::li")
        );

        // 3. Find the target book using RelativeLocator (below & toLeftOf)
        WebElement javaForTestersBook = driver.findElement(
                RelativeLocator.with(By.tagName("li"))
                        .below(testAutomationBook)
                        .toLeftOf(agileTestingBook)
        );

        String actualTitle = javaForTestersBook.findElement(By.tagName("h2")).getText();
        System.out.println("Located Book Title: " + actualTitle);
        System.out.println("Matches 'Java For Testers': " + actualTitle.equals("Java For Testers"));

        driver.quit();
    }
}