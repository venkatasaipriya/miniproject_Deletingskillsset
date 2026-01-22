package Tests.listeners;

import Tests.Base.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.Excelutil;
import utils.ScreenshotUtil;


public class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        record(result, "PASS", null);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshot = ScreenshotUtil.capture(
                DriverFactory.getDriver(), result.getName(), new ConfigReader());
        record(result, "FAIL", screenshot);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        record(result, "SKIP", null);
    }

    private void record(ITestResult result, String status, String screenshotPath) {
        String browser = "unknown";
        ConfigReader config = new ConfigReader();

        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            // ✅ Use the public getter instead of accessing the protected field
            browser = ((BaseTest) instance).getBrowserName();
        }

        String message = result.getThrowable() == null ? "" : result.getThrowable().getMessage();

        Excelutil.writeResult(
                config,
                result.getName(),
                status,
                browser,
                screenshotPath,
                message
        );
    }
}
