package utilities;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String fileName) {

        File src =
                ((TakesScreenshot)driver)
                        .getScreenshotAs(OutputType.FILE);

        String path =
                "screenshots/" + fileName + ".png";

        try {

            FileUtils.copyFile(src, new File(path));

        } catch (IOException e) {

            e.printStackTrace();
        }

        return path;
    }
}