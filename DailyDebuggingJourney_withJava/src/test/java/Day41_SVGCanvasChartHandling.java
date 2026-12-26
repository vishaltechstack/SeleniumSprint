import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Day41_SVGCanvasChartHandling {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Navigate to EMI Calculator
        driver.get("https://emicalculator.net/");

        // 2. Scroll down to the Highcharts pie/bar chart section
        WebElement chartSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".highcharts-series"))
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                chartSection
        );

        // 3. Locate SVG <path> elements inside the pie chart series
        List<WebElement> slices = driver.findElements(
                By.cssSelector(".highcharts-pie-series path.highcharts-point")
        );

        Actions actions = new Actions(driver);

        // 4. Hover over each slice and read the dynamic tooltip text
        for (WebElement slice : slices) {
            actions.moveToElement(slice).perform();
            WebElement tooltip = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".highcharts-tooltip text"))
            );
            System.out.println("Tooltip Value: " + tooltip.getText());
        }

        driver.quit();
    }
}