import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Day23_DragAndDropOperation {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Drag and Drop page
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        // 3. Locate Box A (#column-a) and Box B (#column-b)
        WebElement source = driver.findElement(By.id("column-a"));
        WebElement target = driver.findElement(By.id("column-b"));

        // 4. Perform drag and drop using the Actions class
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();

        // 5. Verify that #column-a now has the header text "B"
        String actualHeader = driver.findElement(By.cssSelector("#column-a header")).getText();
        System.out.println("Column A Header After Swap: " + actualHeader);
        System.out.println("Swap Verified: " + actualHeader.equals("B"));

        // 6. Close the browser session
        driver.quit();
    }
}
