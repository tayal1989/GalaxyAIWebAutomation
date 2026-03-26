package com.galaxyai.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

/**
 * TestNGListener - ITestListener & ISuiteListener for TestNG lifecycle events.
 * Provides console-level logging for suite/test/scenario start, pass, fail, skip.
 * (ExtentReports HTML is handled by the Cucumber adapter plugin in TestRunner.)
 */
public class TestNGListener implements ITestListener, ISuiteListener {

    private static final Logger log = LogManager.getLogger(TestNGListener.class);

    // --- Suite Level ---

    @Override
    public void onStart(ISuite suite) {
        log.info("╔══════════════════════════════════════════════════════╗");
        log.info("  SUITE STARTED: {}", suite.getName());
        log.info("╚══════════════════════════════════════════════════════╝");
    }

    @Override
    public void onFinish(ISuite suite) {
        log.info("╔══════════════════════════════════════════════════════╗");
        log.info("  SUITE FINISHED: {}", suite.getName());
        log.info("╚══════════════════════════════════════════════════════╝");
    }

    // --- Test Level ---

    @Override
    public void onTestStart(ITestResult result) {
        log.info("▶ TEST START  : {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✅ TEST PASSED : {} ({}ms)", result.getName(), getDuration(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("❌ TEST FAILED : {} ({}ms)", result.getName(), getDuration(result));
        if (result.getThrowable() != null) {
            log.error("   Cause: {}", result.getThrowable().getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("⚠️ TEST SKIPPED: {}", result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.warn("⚠️ TEST FAILED (within success %): {}", result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        log.info("── Test Context START: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("── Test Context FINISH: {} | Passed={} Failed={} Skipped={}",
            context.getName(),
            context.getPassedTests().size(),
            context.getFailedTests().size(),
            context.getSkippedTests().size());
    }

    private long getDuration(ITestResult result) {
        return result.getEndMillis() - result.getStartMillis();
    }
}
