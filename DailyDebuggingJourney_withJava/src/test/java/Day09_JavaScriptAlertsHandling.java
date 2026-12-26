import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day09_JavaScriptAlertsHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the JavaScript Alerts page
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // 3. Handle Simple JS Alert (Accept)
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert simpleAlert = driver.switchTo().alert();
        System.out.println("JS Alert Text: " + simpleAlert.getText());
        simpleAlert.accept();
        System.out.println("Alert Result: " + driver.findElement(By.id("result")).getText());

        // 4. Handle JS Confirm Box (Dismiss)
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert confirmAlert = driver.switchTo().alert();
        System.out.println("JS Confirm Text: " + confirmAlert.getText());
        confirmAlert.dismiss();
        System.out.println("Confirm Result: " + driver.findElement(By.id("result")).getText());

        // 5. Handle JS Prompt Box (Send Keys & Accept)
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert promptAlert = driver.switchTo().alert();
        System.out.println("JS Prompt Text: " + promptAlert.getText());
        promptAlert.sendKeys("Vishal Sharma");
        promptAlert.accept();

        String promptResult = driver.findElement(By.id("result")).getText();
        System.out.println("Prompt Result: " + promptResult);
        System.out.println("Result Matches Expected: " + promptResult.equals("You entered: Vishal Sharma"));

        // 6. Close the browser session
        driver.quit();
    }
}