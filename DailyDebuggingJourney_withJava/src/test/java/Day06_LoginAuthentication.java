import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class Day06_LoginAuthentication {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/login");

        // 1. Enter wrong credentials and click Login. Verify the red flash banner appears.
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("wrongUsername");

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("wrongPassword");

        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        Thread.sleep(1000);

        driver.navigate().refresh();
//        usernameInput.clear();
//        passwordInput.clear();
//        loginButton.clear();
//
        Thread.sleep(2000);
        // 2. Enter correct credentials and click Login. Verify the green flash banner appears.
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("tomsmith");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("SuperSecretPassword!");

        WebElement login = driver.findElement(By.cssSelector("button[type='submit']"));
        login.click();

        WebElement logout = driver.findElement(By.cssSelector("a[href='/logout']"));
        logout.click();


        Thread.sleep(5000);
        driver.quit();
    }
}
