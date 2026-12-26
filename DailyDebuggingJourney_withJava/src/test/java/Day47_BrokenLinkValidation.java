import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.time.Duration;
import java.util.List;

public class Day47_BrokenLinkValidation {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Navigate to DemoQA Broken Links page
        driver.get("https://demoqa.com/broken");

        // 2. Collect all <a> tags and ping their href URLs via HttpURLConnection
        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            HttpURLConnection conn = (HttpURLConnection) URI.create(url).toURL().openConnection();
            conn.setRequestMethod("GET");
            conn.connect();
            int statusCode = conn.getResponseCode();
            System.out.println(url + " -> HTTP " + statusCode + " | Broken (>=400): " + (statusCode >= 400));
            conn.disconnect();
        }

        driver.quit();
    }
}