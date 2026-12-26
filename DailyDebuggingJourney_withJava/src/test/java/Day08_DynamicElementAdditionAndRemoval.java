import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Day08_DynamicElementAdditionAndRemoval {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 2. Navigate to the Add/Remove Elements page
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // 3. Locate the "Add Element" button and click it 5 times inside a loop
        WebElement addElementButton = driver.findElement(By.xpath("//button[text()='Add Element']"));
        for (int i = 0; i < 5; i++) {
            addElementButton.click();
        }

        // 4. Find all "Delete" buttons and verify the list size is 5
        List<WebElement> deleteButtons = driver.findElements(By.cssSelector("button.added-manually"));
        int initialCount = deleteButtons.size();
        System.out.println("Initial Delete Buttons Count: " + initialCount);
        System.out.println("Count is 5: " + (initialCount == 5));

        // 5. Click the first 3 "Delete" buttons
        for (int i = 0; i < 3; i++) {
            deleteButtons.get(i).click();
        }

        // 6. Re-fetch the remaining "Delete" buttons and verify the size is 2
        List<WebElement> remainingButtons = driver.findElements(By.cssSelector("button.added-manually"));
        int remainingCount = remainingButtons.size();
        System.out.println("Remaining Delete Buttons Count: " + remainingCount);
        System.out.println("Count is 2: " + (remainingCount == 2));

        // 7. Close the browser session
        driver.quit();
    }
}