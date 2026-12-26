import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v130.network.Network;
import org.openqa.selenium.devtools.v130.network.model.ConnectionType;

import java.time.Duration;
import java.util.Optional;

public class Day44_NetworkThrottlingTest {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 1. Create DevTools session and emulate slow 3G throttling
        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
        devTools.send(Network.emulateNetworkConditions(
                false,                      // offline
                500,                        // latency (ms)
                50000,                      // downloadThroughput (bytes/sec)
                20000,                      // uploadThroughput (bytes/sec)
                Optional.of(ConnectionType.CELLULAR3G),
                Optional.empty(),
                Optional.empty(),
                Optional.empty()
        ));

        // 2. Measure total page load time
        long startTime = System.currentTimeMillis();
        driver.get("https://the-internet.herokuapp.com/slow");
        long endTime = System.currentTimeMillis();

        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Total Load Time under Slow 3G: " + (endTime - startTime) + " ms");

        driver.quit();
    }
}