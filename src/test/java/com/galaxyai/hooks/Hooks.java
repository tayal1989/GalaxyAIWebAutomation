package com.galaxyai.hooks;

import com.galaxyai.framework.driver.DriverManager;
import com.galaxyai.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Hooks - Cucumber lifecycle hooks wired to DriverManager.
 *
 *  @Before  → init WebDriver
 *  @After   → quit WebDriver, attach screenshot on failure
 *  @AfterStep → attach screenshot on any failed step (for detailed reporting)
 */
public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        log.info("===== SCENARIO START: [{}] =====", scenario.getName());
        DriverManager.initDriver();
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            log.warn("Step FAILED in scenario: [{}] - capturing screenshot", scenario.getName());
            // Attach screenshot directly into the Cucumber report
            scenario.attach(
                java.util.Base64.getDecoder().decode(ScreenshotUtil.captureBase64()),
                "image/png",
                "FailedStep_" + scenario.getName()
            );
        }
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            log.error("===== SCENARIO FAILED: [{}] =====", scenario.getName());
            // Final screenshot on scenario failure
            try {
                scenario.attach(
                    java.util.Base64.getDecoder().decode(ScreenshotUtil.captureBase64()),
                    "image/png",
                    "FailureScreenshot_" + scenario.getName()
                );
            } catch (Exception e) {
                log.error("Could not attach failure screenshot: {}", e.getMessage());
            }
        } else {
            log.info("===== SCENARIO PASSED: [{}] =====", scenario.getName());
        }
        DriverManager.quitDriver();
    }
}
