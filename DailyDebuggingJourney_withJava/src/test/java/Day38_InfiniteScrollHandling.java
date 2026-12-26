import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Day38_InfiniteScrollHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://the-internet.herokuapp.com/infinite_scroll");

        By blockLocator = By.cssSelector(".jscroll-added");
        int targetCount = 10;

        // Scroll dynamically until at least 10 .jscroll-added divs exist
        while (driver.findElements(blockLocator).size() < targetCount) {
            int currentCount = driver.findElements(blockLocator).size();
            js.executeScript("window.scrollBy(0, 1000);");

            // Wait until at least one new block appears
            wait.until(d -> d.findElements(blockLocator).size() > currentCount);
        }

        int finalCount = driver.findElements(blockLocator).size();
        System.out.println("Target reached! Total .jscroll-added paragraphs: " + finalCount);

        driver.quit();
    }
}