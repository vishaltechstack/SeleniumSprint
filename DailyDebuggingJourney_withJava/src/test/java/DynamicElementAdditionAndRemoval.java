import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class DynamicElementAdditionAndRemoval {

    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 2. Navigate to the Add/Remove Elements page
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // 3. Locate the "Add Element" button and click it 5 times
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add Element']"));
        for (int i = 0; i < 5; i++) {
            addButton.click();
        }

        // 4. Find all "Delete" buttons and verify the count is 5
        List<WebElement> deleteButtons = driver.findElements(By.cssSelector("button.added-manually"));
        System.out.println("Delete buttons added: " + deleteButtons.size());
        System.out.println("Is count equal to 5: " + (deleteButtons.size() == 5));

        // 5. Click the first 3 "Delete" buttons
        for (int i = 0; i < 3; i++) {
            deleteButtons.get(i).click();
        }

        // 6. Re-query the DOM and verify the remaining count is 2
        List<WebElement> remainingButtons = driver.findElements(By.cssSelector("button.added-manually"));
        System.out.println("Remaining delete buttons: " + remainingButtons.size());
        System.out.println("Is count equal to 2: " + (remainingButtons.size() == 2));

        // 7. Close the browser session
        driver.quit();
    }
}
