import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Day28_FileDownloadVerification {
    public static void main(String[] args) {
        // 1. Define a custom download folder inside your project directory
        String downloadDirPath = System.getProperty("user.dir") + File.separator + "downloads";
        File downloadDir = new File(downloadDirPath);
        downloadDir.mkdirs();

        // Configure ChromeOptions to use the custom download directory
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir.getAbsolutePath());
        prefs.put("download.prompt_for_download", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        // 2. Launch Chrome with the configured options
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://the-internet.herokuapp.com/download");

        // 3. Locate and click the first downloadable file link
        WebElement firstFileLink = driver.findElement(By.cssSelector(".example a"));
        String expectedFileName = firstFileLink.getText();
        File downloadedFile = new File(downloadDir, expectedFileName);
        firstFileLink.click();

        // 4. Poll the directory until the file exists and finishes downloading (not .crdownload)
        Wait<File> wait = new FluentWait<>(downloadedFile)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500))
                .withMessage("Timed out waiting for file download: " + expectedFileName);

        boolean isDownloaded = wait.until(file ->
                file.exists() && file.length() > 0 && !file.getName().endsWith(".crdownload")
        );

        System.out.println("Downloaded File Name: " + expectedFileName);
        System.out.println("Saved Path: " + downloadedFile.getAbsolutePath());
        System.out.println("File Exists & Completed: " + isDownloaded);

        driver.quit();
    }
}