

package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String name, ConfigReader config) {
        try {
            String screenshotsDir = config.get("screenshotsDir");
            Path dir = Path.of(screenshotsDir);
            Files.createDirectories(dir);

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path dest = dir.resolve(name + "_" + ts + ".png");
            Files.copy(src.toPath(),dest);


            return dest.toAbsolutePath().toString();


        } catch (Exception e) {
            return "Failed to capture screenshot: " + e.getMessage();
        }
    }
}



