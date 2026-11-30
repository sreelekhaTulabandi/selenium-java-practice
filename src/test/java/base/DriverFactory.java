package base;

import java.util.Locale;
import java.util.logging.Level;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.logging.LoggingPreferences;

/** Creates configured Chrome, Firefox or Edge sessions for local execution. */
public final class DriverFactory {
    private DriverFactory() { }

    public static WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome").trim().toLowerCase(Locale.ROOT);
        return switch (browser) {
            case "chrome" -> new ChromeDriver(chromeOptions());
            case "firefox" -> new FirefoxDriver(firefoxOptions());
            case "edge" -> new EdgeDriver(edgeOptions());
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser + ". Supported: chrome, firefox, edge");
        };
    }

    public static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        applyCommonSettings(options);
        LoggingPreferences logging = new LoggingPreferences();
        logging.enable("browser", Level.ALL);
        options.setCapability("goog:loggingPrefs", logging);
        return options;
    }

    public static FirefoxOptions firefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        applyCommonSettings(options);
        if (Boolean.parseBoolean(System.getProperty("incognito", "false"))) {
            options.addArguments("-private");
        }
        return options;
    }

    public static EdgeOptions edgeOptions() {
        EdgeOptions options = new EdgeOptions();
        applyCommonSettings(options);
        if (Boolean.parseBoolean(System.getProperty("incognito", "false"))) {
            options.addArguments("--inprivate");
        }
        return options;
    }

    private static void applyCommonSettings(org.openqa.selenium.MutableCapabilities options) {
        String strategy = System.getProperty("pageLoadStrategy", "normal")
                .trim().toUpperCase(Locale.ROOT);
        try {
            options.setCapability("pageLoadStrategy", PageLoadStrategy.valueOf(strategy));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Unsupported pageLoadStrategy: " + strategy
                    + ". Supported values: normal, eager, none", exception);
        }
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            if (options instanceof ChromeOptions || options instanceof EdgeOptions) {
                options.setCapability("goog:chromeOptions",
                        java.util.Map.of("args", java.util.List.of("--headless=new", "--window-size=1440,900")));
            } else if (options instanceof FirefoxOptions firefox) {
                firefox.addArguments("-headless", "--width=1440", "--height=900");
            }
        }
        if (Boolean.parseBoolean(System.getProperty("disableNotifications", "true"))
                && (options instanceof ChromeOptions || options instanceof EdgeOptions)) {
            options.setCapability("prefs", java.util.Map.of(
                    "profile.default_content_setting_values.notifications", 2));
            if (options instanceof ChromeOptions chrome) {
                chrome.addArguments("--disable-notifications");
            } else if (options instanceof EdgeOptions edge) {
                edge.addArguments("--disable-notifications");
            }
        }
    }
}
