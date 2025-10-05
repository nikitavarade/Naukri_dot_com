package base;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BaseTest {
    protected static WebDriver driver;
    protected static ConfigReader config = new ConfigReader();

    public static void initializeDriver() {
        driver = BrowserFactory.initDriver(config.getProperty("browser"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(config.getProperty("url"));
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
