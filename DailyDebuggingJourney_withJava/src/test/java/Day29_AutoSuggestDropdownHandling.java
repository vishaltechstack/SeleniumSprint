import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Day29_AutoSuggestDropdownHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome and maximize the window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the Automation Practice page
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // 3. Locate the "Suggession Class Example" input box and type "Ind"
        WebElement autoSuggestInput = driver.findElement(By.id("autocomplete"));
        autoSuggestInput.sendKeys("Ind");

        // 4. Wait for the dynamic suggestion list items (li.ui-menu-item) to appear
        List<WebElement> options = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("li.ui-menu-item div"))
        );

        // 5. Find and click the option whose text equals "India"
        options.stream()
                .filter(option -> option.getText().equalsIgnoreCase("India"))
                .findFirst()
                .ifPresent(WebElement::click);

        // 6. Verify the selected value in the input box
        System.out.println("Selected Value: " + autoSuggestInput.getAttribute("value"));

        // 7. Close the browser session
        driver.quit();
    }
}