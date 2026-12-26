import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Day40_TableSortingVerification {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/tables");

        // 1. Click the "Last Name" column header in Table 1 to sort alphabetically
        driver.findElement(By.cssSelector("#table1 thead th:nth-child(1)")).click();

        // 2. Extract all last names from column 1 into actualList
        List<WebElement> cells = driver.findElements(By.cssSelector("#table1 tbody tr td:nth-child(1)"));
        List<String> actualList = new ArrayList<>();
        for (WebElement cell : cells) {
            actualList.add(cell.getText().trim());
        }

        // 3. Copy and sort programmatically using Collections.sort()
        List<String> sortedList = new ArrayList<>(actualList);
        Collections.sort(sortedList);

        // 4. Verify the UI order matches the sorted order
        System.out.println("Actual Order:   " + actualList);
        System.out.println("Expected Order: " + sortedList);
        System.out.println("Is Sorted Correctly: " + actualList.equals(sortedList));

        driver.quit();
    }
}