import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Day42_GeolocationMocking {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Override browser GPS coordinates to Tokyo, Japan using CDP
        Map<String, Object> params = new HashMap<>();
        params.put("latitude", 35.6762);
        params.put("longitude", 139.6503);
        params.put("accuracy", 1);

        ((ChromiumDriver) driver).executeCdpCommand("Emulation.setGeolocationOverride", params);

        // 2. Open the geolocation page and click "Where am I?"
        driver.get("https://the-internet.herokuapp.com/geolocation");
        driver.findElement(By.xpath("//button[text()='Where am I?']")).click();

        // 3. Read and verify spoofed latitude and longitude
        WebElement lat = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lat-value")));
        WebElement lon = driver.findElement(By.id("long-value"));

        System.out.println("Displayed Latitude: " + lat.getText());
        System.out.println("Displayed Longitude: " + lon.getText());
        System.out.println("Matches Tokyo Lat: " + lat.getText().equals("35.6762"));
        System.out.println("Matches Tokyo Lon: " + lon.getText().equals("139.6503"));

        driver.quit();
    }
}