

package Tests.Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.DriverFactory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
//public Logger logger;
public class BaseTest {

    protected WebDriver driver;
    protected ConfigReader config;
    protected String browserName;
//    logger=LogManager.getLogger(this.getClass());
    protected final Logger logger = LogManager.getLogger(getClass());
    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional String browserFromXml) {
        config = new ConfigReader();
        browserName = (browserFromXml == null || browserFromXml.isBlank())
                ? config.get("browser")
                : browserFromXml;

        int implicitWait = config.getInt("implicitWait", 10);
        driver = DriverFactory.initDriver(browserName, implicitWait);
        driver.get(config.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    // ✅ Public getter so other packages (listeners) can read it
    public String getBrowserName() {
        return browserName;
    }
}
