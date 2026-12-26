import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Day39_PaginatedTableSearch {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://datatables.net/examples/basic_init/zero_configuration.html");

        String targetEmployee = "Zorita Serrano";
        String salary = null;

        while (true) {
            List<WebElement> rows = driver.findElements(By.cssSelector("#example tbody tr"));

            for (WebElement row : rows) {
                String name = row.findElement(By.cssSelector("td:nth-child(1)")).getText().trim();
                if (name.equals(targetEmployee)) {
                    salary = row.findElement(By.cssSelector("td:nth-child(6)")).getText().trim();
                    break;
                }
            }

            if (salary != null) {
                break;
            }

            // Locate the "Next" pagination button (DataTables v2 uses button.dt-paging-button.next)
            WebElement nextButton = driver.findElement(By.cssSelector("button.dt-paging-button.next"));
            String classAttr = nextButton.getAttribute("class");
            if (classAttr != null && classAttr.contains("disabled")) {
                break;
            }

            nextButton.click();
        }

        System.out.println(targetEmployee + " Salary: " + salary);
        driver.quit();
    }
}