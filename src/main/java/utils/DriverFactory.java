

package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver initDriver(String browser, int implicitWaitSec) {
        WebDriver driver;

        switch (browser.toLowerCase().trim()) {
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions eOpts = new EdgeOptions();
                eOpts.addArguments("--start-maximized");
                eOpts.addArguments("--remote-allow-origins=*");
                driver = new EdgeDriver(eOpts);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions cOpts = new ChromeOptions();
                cOpts.addArguments("--start-maximized");
                cOpts.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(cOpts);
                break;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitSec));
        tlDriver.set(driver);
        return driver;
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            driver.quit();
            tlDriver.remove();
        }
    }
}

