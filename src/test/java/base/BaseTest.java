package base;

import config.Config;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Semaphore;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;

public abstract class BaseTest {
    // TestNG schedules provider rows separately from regular methods. Limit total browsers.
    private static final Semaphore SLOTS = new Semaphore(3, true);
    private static final ThreadLocal<WebDriver> DRIVERS = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return DRIVERS.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        String browser = Config.browser().toLowerCase(Locale.ROOT);
        boolean headless = Config.headless();
        Map<String, Object> preferences = Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false
        );

        SLOTS.acquireUninterruptibly();
        try {
            DRIVERS.set(createDriver(browser, headless, preferences));
        } catch (RuntimeException | Error failure) {
            SLOTS.release();
            throw failure;
        }
        getDriver().manage().window().setSize(new Dimension(1920, 1080));
        new LoginPage(getDriver()).open();
    }

    private WebDriver createDriver(String browser, boolean headless, Map<String, Object> preferences) {
        return switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("prefs", preferences);
                if (headless) options.addArguments("--headless=new");
                if (System.getProperty("chrome.binary") != null) {
                    options.setBinary(System.getProperty("chrome.binary"));
                }
                yield new ChromeDriver(options);
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.setExperimentalOption("prefs", preferences);
                if (headless) options.addArguments("--headless=new");
                yield new EdgeDriver(options);
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser() {
        try {
            if (getDriver() != null) getDriver().quit();
        } finally {
            boolean acquired = getDriver() != null;
            DRIVERS.remove();
            if (acquired) SLOTS.release();
        }
    }
}
