package grid;

import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

/** Runs remotely when -Dgrid.url is supplied; otherwise it is safely skipped. */
public class RemoteGridExecutionTest {
    @Test(groups = {"grid", "smoke"})
    public void executeSmokeCheckOnRemoteSeleniumGrid() throws Exception {
        String gridUrl = System.getProperty("grid.url", "").trim();
        if (gridUrl.isEmpty()) {
            throw new SkipException("Set -Dgrid.url=http://localhost:4444 to run this Grid test");
        }

        WebDriver driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), new ChromeOptions());
        try {
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.get("https://the-internet.herokuapp.com/");
            Assert.assertTrue(driver.getTitle().contains("The Internet"));
        } finally {
            driver.quit();
        }
    }
}
