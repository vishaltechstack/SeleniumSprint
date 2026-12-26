import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day21_NestedFramesHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Nested Frames page
        driver.get("https://the-internet.herokuapp.com/nested_frames");

        // 3. Switch to the outer "frame-top" first
        driver.switchTo().frame("frame-top");

        // 4. Inside "frame-top", switch to the nested "frame-middle" and print its text
        driver.switchTo().frame("frame-middle");
        String middleText = driver.findElement(By.id("content")).getText();
        System.out.println("Middle Frame Text: " + middleText);

        // 5. Reset back to the root HTML document
        driver.switchTo().defaultContent();

        // 6. Switch to "frame-bottom" and print its text
        driver.switchTo().frame("frame-bottom");
        String bottomText = driver.findElement(By.tagName("body")).getText();
        System.out.println("Bottom Frame Text: " + bottomText);

        // 7. Close the browser session
        driver.quit();
    }
}