import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;

public class Day49_FluentWaitImplementation {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Navigate to Dynamic Content page
        driver.get("https://the-internet.herokuapp.com/dynamic_content");

        // 2. Configure custom FluentWait: 15s timeout, 250ms polling, ignoring NoSuchElementException
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(NoSuchElementException.class);

        // 3. Pass a custom lambda condition checking dynamic content text length
        WebElement dynamicBlock = fluentWait.until(d -> {
            WebElement textBlock = d.findElement(By.cssSelector("#content .row .large-10"));
            return textBlock.getText().trim().length() > 20 ? textBlock : null;
        });

        System.out.println("Dynamic Content Captured: " + dynamicBlock.getText());
        driver.quit();
    }
}