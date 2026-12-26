import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Day35_DisappearingElementsHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/disappearing_elements");

        By galleryLocator = By.linkText("Gallery");
        boolean found = false;

        // Retry up to 10 times until "Gallery" renders
        for (int attempt = 1; attempt <= 10; attempt++) {
            List<WebElement> galleryLinks = driver.findElements(galleryLocator);
            if (!galleryLinks.isEmpty()) {
                System.out.println("Found 'Gallery' on attempt " + attempt);
                galleryLinks.get(0).click();
                found = true;
                break;
            }
            System.out.println("Attempt " + attempt + ": 'Gallery' not found. Refreshing...");
            driver.navigate().refresh();
        }

        System.out.println("Current URL after search: " + driver.getCurrentUrl() + " (Found: " + found + ")");
        driver.quit();
    }
}