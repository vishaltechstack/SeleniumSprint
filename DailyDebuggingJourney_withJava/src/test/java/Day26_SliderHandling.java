import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day26_SliderHandling {
    public static void main(String[] args) {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Horizontal Slider page
        driver.get("https://the-internet.herokuapp.com/horizontal_slider");

        // 3. Locate the range slider <input> and the value display <span>
        WebElement slider = driver.findElement(By.cssSelector("input[type='range']"));
        WebElement rangeValue = driver.findElement(By.id("range"));

        // 4. Focus the slider
        slider.click();

        // 5. Move the slider right step-by-step until the displayed value equals "4.5"
        String targetValue = "4.5";
        while (!rangeValue.getText().equals(targetValue)) {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }

        // 6. Verify and print the final slider value
        String actualValue = rangeValue.getText();
        System.out.println("Final Slider Value: " + actualValue);
        System.out.println("Value Matches Target (4.5): " + actualValue.equals(targetValue));

        // 7. Close the browser session
        driver.quit();
    }
}