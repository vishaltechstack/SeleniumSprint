import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day33_CookieManagement {
    public static void main(String[] args) {
        // 1. Launch Chrome and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to SauceDemo and log in normally
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("Logged in URL: " + driver.getCurrentUrl());

        // 3. Capture the 'session-username' cookie
        Cookie savedCookie = driver.manage().getCookieNamed("session-username");
        System.out.println("Saved Cookie: " + savedCookie);

        // 4. Delete all cookies and refresh to confirm logout
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();
        System.out.println("URL after deleting cookies & refresh: " + driver.getCurrentUrl());

        // 5. Re-add the saved cookie and navigate directly to /inventory.html
        driver.manage().addCookie(savedCookie);
        driver.get("https://www.saucedemo.com/inventory.html");
        System.out.println("URL after re-adding cookie: " + driver.getCurrentUrl());

        // 6. Close browser session
        driver.quit();
    }
}