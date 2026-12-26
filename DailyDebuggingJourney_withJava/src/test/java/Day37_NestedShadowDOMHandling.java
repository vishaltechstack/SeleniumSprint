import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day37_NestedShadowDOMHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://books-pwakit.appspot.com/");

        // 1. Locate the outer host <book-app> and enter its shadow root
        WebElement bookApp = driver.findElement(By.cssSelector("book-app"));
        SearchContext bookAppShadow = bookApp.getShadowRoot();

        // 2. Traverse inside to <app-header> -> <app-toolbar> -> <book-input-decorator>
        WebElement searchInput = bookAppShadow
                .findElement(By.cssSelector("app-header"))
                .findElement(By.cssSelector("app-toolbar"))
                .findElement(By.cssSelector("book-input-decorator"))
                .findElement(By.cssSelector("#input"));

        // 3. Type "Selenium" and press ENTER
        searchInput.sendKeys("Selenium" + Keys.ENTER);

        System.out.println("Searched for 'Selenium' inside nested Shadow DOM.");
        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.quit();
    }
}