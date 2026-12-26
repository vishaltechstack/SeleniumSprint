import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class Day22_MouseHoverActions {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Hovers page
        driver.get("https://the-internet.herokuapp.com/hovers");

        // 3. Create an instance of the Actions class
        Actions actions = new Actions(driver);

        // 4. Find all avatar <div> elements
        List<WebElement> avatars = driver.findElements(By.cssSelector("div.figure"));

        // 5. Hover over each avatar and verify the hidden name and profile link
        for (int i = 0; i < avatars.size(); i++) {
            WebElement avatar = avatars.get(i);

            // Move mouse over the avatar image
            actions.moveToElement(avatar).perform();

            // Locate the caption elements inside the current avatar block
            WebElement userName = avatar.findElement(By.cssSelector(".figcaption h5"));
            WebElement profileLink = avatar.findElement(By.cssSelector(".figcaption a"));

            System.out.println("Avatar " + (i + 1) + " Name Displayed: " + userName.isDisplayed() + " -> " + userName.getText());
            System.out.println("Avatar " + (i + 1) + " Link Displayed: " + profileLink.isDisplayed() + " -> " + profileLink.getAttribute("href"));
        }

        // 6. Close the browser session
        driver.quit();
    }
}