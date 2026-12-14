package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class day03_login_authentication_flow {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement first_checkbox = driver.findElement(By.cssSelector("input[type='checkbox']"));
        first_checkbox.click();

        WebElement second_checkbox = driver.findElement(By.xpath("//input[@type='checkbox'][2]"));
        if (second_checkbox.isSelected()) {          // Check if the second checkbox is selected
            second_checkbox.click();                 // If it is selected, click to deselect it
        }

        Assert.assertTrue(first_checkbox.isSelected());        // Verify that the first checkbox is selected
        Assert.assertFalse(second_checkbox.isSelected());      // Verify that the second checkbox is not selected

        Thread.sleep(2000);
        driver.quit();
    }
}