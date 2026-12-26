import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v130.network.Network;
import org.openqa.selenium.devtools.v130.network.model.Response;

import java.time.Duration;
import java.util.Optional;

public class Day43_NetworkTrafficMonitoring {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Initialize Selenium 4 DevTools session
        DevTools devTools = driver.getDevTools();
        devTools.createSession();

        // 2. Enable Network domain and listen for responses
        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
        devTools.addListener(Network.responseReceived(), responseReceived -> {
            Response res = responseReceived.getResponse();
            int status = res.getStatus();
            String url = res.getUrl();
            boolean isTargetStatus = (status == 200 || status == 404);
            System.out.println("[" + status + "] " + url + " (Match 200/404: " + isTargetStatus + ")");
        });

        // 3. Navigate and trigger API link clicks
        driver.get("https://demoqa.com/links");
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement createdLink = driver.findElement(By.id("created"));
        WebElement noContentLink = driver.findElement(By.id("no-content"));
        WebElement notFoundLink = driver.findElement(By.id("invalid-url"));

        js.executeScript("arguments[0].click();", createdLink);
        js.executeScript("arguments[0].click();", noContentLink);
        js.executeScript("arguments[0].click();", notFoundLink);

        Thread.sleep(2000);
        driver.quit();
    }
}