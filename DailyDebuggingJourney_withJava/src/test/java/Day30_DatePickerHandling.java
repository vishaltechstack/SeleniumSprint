import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Day30_DatePickerHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Navigate to the DemoQA Date Picker page
        driver.get("https://demoqa.com/date-picker");

        // 3. Click the "Select Date" input box to open the calendar popup
        WebElement dateInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("datePickerMonthYearInput"))
        );
        dateInput.click();

        // 4. Use the Select class to choose "May" from the month dropdown
        WebElement monthDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("select.react-datepicker__month-select"))
        );
        Select monthSelect = new Select(monthDropdown);
        monthSelect.selectByVisibleText("May");

        // 5. Use the Select class to choose "2027" from the year dropdown
        WebElement yearDropdown = driver.findElement(By.cssSelector("select.react-datepicker__year-select"));
        Select yearSelect = new Select(yearDropdown);
        yearSelect.selectByVisibleText("2027");

        // 6. Locate day "15" excluding days from the previous/next month and click it
        WebElement day15 = driver.findElement(
                By.xpath("//div[contains(@class,'react-datepicker__day') and not(contains(@class,'outside-month')) and text()='15']")
        );
        day15.click();

        // 7. Print the selected date value to verify
        System.out.println("Selected Date: " + dateInput.getAttribute("value"));

        // 8. Close the browser session
        driver.quit();
    }
}