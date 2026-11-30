package crossbrowser;

import base.BaseTest;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

/** One browser-independent smoke check, selectable with -Dbrowser=chrome|firefox|edge. */
public class CrossBrowserSmokeTest extends BaseTest {
    @Test(groups = {"smoke", "cross-browser"})
    public void homePageLoadsInConfiguredBrowser() {
        getDriver().get("https://the-internet.herokuapp.com/");
        Capabilities capabilities = ((RemoteWebDriver) getDriver()).getCapabilities();
        Assert.assertTrue(capabilities.getBrowserName() != null
                && !capabilities.getBrowserName().isBlank());
        Assert.assertTrue(getDriver().getTitle().contains("The Internet"));
    }
}
