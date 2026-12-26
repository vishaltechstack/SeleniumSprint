import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;
import java.util.List;

public class Day07_BrokenImageDetection {
    public static void main(String[] args) throws InterruptedException {
        // 1. Launch Chrome browser and maximize window
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 2. Navigate to the Broken Images page
        driver.get("https://the-internet.herokuapp.com/broken_images");

        // 3. Find all <img> tags on the page and store them in a list
        List<WebElement> images = driver.findElements(By.tagName("img"));
        System.out.println("Total number of images on the page: " + images.size());

        // 4. Loop through each image and check its naturalWidth property
        for (WebElement image : images) {
            String src = image.getAttribute("src");
            String naturalWidth = image.getAttribute("naturalWidth");
            boolean isBroken = "0".equals(naturalWidth);

            System.out.println("Image: " + src + " | naturalWidth: " + naturalWidth + " | Is Broken: " + isBroken);
        }

        Thread.sleep(3000);
        driver.quit();
    }
}
