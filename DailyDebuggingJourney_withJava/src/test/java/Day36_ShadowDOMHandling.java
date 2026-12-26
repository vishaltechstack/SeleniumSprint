import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day36_ShadowDOMHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/shadowdom");

        // 1. Locate the shadow host element using CSS Selector
        WebElement shadowHost = driver.findElement(By.cssSelector("my-paragraph"));

        // 2. Pierce the open #shadow-root using Selenium 4+ native getShadowRoot()
        SearchContext shadowRoot = shadowHost.getShadowRoot();

        // 3. Locate the element inside the Shadow DOM SearchContext
        WebElement innerParagraph = shadowRoot.findElement(By.cssSelector("p"));
        System.out.println("Shadow DOM text: " + innerParagraph.getText());

        driver.quit();
    }
}