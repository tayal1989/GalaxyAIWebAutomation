package com.galaxyai.utils;

import com.galaxyai.framework.driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil - Captures and saves screenshots for failed scenarios.
 */
public class ScreenshotUtil {

    private static final Logger log = LogManager.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_DIR = "test-output/screenshots/";

    private ScreenshotUtil() { /* utility class */ }

    /**
     * Captures a screenshot for the given scenario name.
     * @return absolute path to the saved screenshot file
     */
    public static String capture(String scenarioName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String safeName = scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_");
        String filePath = SCREENSHOT_DIR + safeName + "_" + timestamp + ".png";

        try {
            WebDriver driver = DriverManager.getDriver();
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(filePath);
            FileUtils.copyFile(screenshot, dest);
            log.info("Screenshot saved: {}", dest.getAbsolutePath());
            return dest.getAbsolutePath();
        } catch (IOException e) {
            log.error("Failed to save screenshot: {}", e.getMessage());
            return "";
        }
    }

    /**
     * Returns the screenshot as a base64 string (for embedding in ExtentReports).
     */
    public static String captureBase64() {
        try {
            WebDriver driver = DriverManager.getDriver();
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            log.error("Failed to capture base64 screenshot: {}", e.getMessage());
            return "";
        }
    }
}
