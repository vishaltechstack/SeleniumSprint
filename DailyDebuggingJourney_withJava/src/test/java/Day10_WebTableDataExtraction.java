import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Day10_WebTableDataExtraction {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the tables practice page
        driver.get("https://the-internet.herokuapp.com/tables");

        // 3. Locate Table 1 by its ID
        WebElement table1 = driver.findElement(By.id("table1"));

        // 4. Find all <tr> rows inside <tbody> of Table 1
        List<WebElement> rows = table1.findElements(By.cssSelector("tbody tr"));

        // 5. Loop through the rows, check for "Bach", and print the 3rd <td> (Email)
        for (WebElement row : rows) {
            if (row.getText().contains("Bach")) {
                String email = row.findElement(By.cssSelector("td:nth-child(3)")).getText();
                System.out.println("Frank Bach's Email: " + email);
            }
        }

        // 6. Close the browser session
        driver.quit();
    }
}