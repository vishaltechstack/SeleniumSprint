import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Day19_MultipleWindowsHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the Multiple Windows page
        driver.get("https://the-internet.herokuapp.com/windows");

        // 3. Store the original window handle
        String parentWindow = driver.getWindowHandle();

        // 4. Click "Click Here" to open a new tab
        driver.findElement(By.linkText("Click Here")).click();

        // 5. Wait until 2 tabs are open, then get all handles as a List
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        List<String> allWindows = new ArrayList<>(driver.getWindowHandles());

        // 6. Switch to the newly opened tab (index 1)
        allWindows.remove(parentWindow);
        String newTab = allWindows.get(0);
        driver.switchTo().window(newTab);

        // 7. Verify the heading "New Window" on the new tab
        String heading = driver.findElement(By.tagName("h3")).getText();
        System.out.println("New Tab Heading: " + heading);
        System.out.println("Heading Matches Expected: " + heading.equals("New Window"));

        // 8. Close the new tab
        driver.close();

        // 9. Switch back to the original tab
        driver.switchTo().window(parentWindow);
        System.out.println("Back on Original Tab Title: " + driver.getTitle());

        // 10. Close the browser session
        driver.quit();
    }
}