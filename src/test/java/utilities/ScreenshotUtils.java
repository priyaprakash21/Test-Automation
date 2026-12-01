package utilities;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static void captureScreen(
            WebDriver driver,
            String testName) {

        File screenshot =
                ((TakesScreenshot)driver)
                .getScreenshotAs(OutputType.FILE);
    }
}