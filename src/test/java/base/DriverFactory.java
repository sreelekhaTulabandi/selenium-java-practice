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
        applyPageLoadStrategy(options);
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new", "--window-size=1440,900");
        }
        if (Boolean.parseBoolean(System.getProperty("incognito", "false"))) {
            options.addArguments("--incognito");
        }
        if (Boolean.parseBoolean(System.getProperty("disableNotifications", "true"))) {
            options.addArguments("--disable-notifications");
            options.setExperimentalOption("prefs", java.util.Map.of(
                    "profile.default_content_setting_values.notifications", 2));
        }
        LoggingPreferences logging = new LoggingPreferences();
        logging.enable("browser", Level.ALL);
        options.setCapability("goog:loggingPrefs", logging);
        return options;
    }

    public static FirefoxOptions firefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        applyPageLoadStrategy(options);
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("-headless", "--width=1440", "--height=900");
        }
        if (Boolean.parseBoolean(System.getProperty("incognito", "false"))) {
            options.addArguments("-private");
        }
        return options;
    }

    public static EdgeOptions edgeOptions() {
        EdgeOptions options = new EdgeOptions();
        applyPageLoadStrategy(options);
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new", "--window-size=1440,900");
        }
        if (Boolean.parseBoolean(System.getProperty("incognito", "false"))) {
            options.addArguments("--inprivate");
        }
        if (Boolean.parseBoolean(System.getProperty("disableNotifications", "true"))) {
            options.addArguments("--disable-notifications");
            options.setExperimentalOption("prefs", java.util.Map.of(
                    "profile.default_content_setting_values.notifications", 2));
        }
        return options;
    }

    private static void applyPageLoadStrategy(
            org.openqa.selenium.remote.AbstractDriverOptions<?> options) {
        String strategy = System.getProperty("pageLoadStrategy", "normal")
                .trim().toUpperCase(Locale.ROOT);
        try {
            options.setPageLoadStrategy(PageLoadStrategy.valueOf(strategy));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Unsupported pageLoadStrategy: " + strategy
                    + ". Supported values: normal, eager, none", exception);
        }
    }
}
