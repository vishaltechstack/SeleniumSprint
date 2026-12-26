import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day34_StaleElementHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/dynamic_content");

        // 1. Locate the first paragraph of text on the page
        By firstParagraphLocator = By.cssSelector("#content .row .large-10");
        WebElement oldParagraph = driver.findElement(firstParagraphLocator);

        // 2. Click the "click here" link to force a DOM reload
        driver.findElement(By.linkText("click here")).click();

        // 3. Catch StaleElementReferenceException and re-locate the element
        try {
            System.out.println("Old text: " + oldParagraph.getText());
        } catch (StaleElementReferenceException e) {
            System.out.println("Caught StaleElementReferenceException! Re-locating element...");
            WebElement refreshedParagraph = driver.findElement(firstParagraphLocator);
            System.out.println("New text: " + refreshedParagraph.getText());
        }

        driver.quit();
    }
}