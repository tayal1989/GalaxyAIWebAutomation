package com.galaxyai.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestRunner - Bridges Cucumber and TestNG.
 * Extends AbstractTestNGCucumberTests so TestNG can discover and run scenarios.
 *
 * plugin = "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
 * activates the ExtentReports Cucumber adapter (config in extent.properties).
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = {"com.galaxyai.stepdefs", "com.galaxyai.hooks"},
        tags      = "not @Ignore",
        plugin    = {
                "pretty",
                "html:test-output/cucumber-reports/cucumber.html",
                "json:test-output/cucumber-reports/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        publish    = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Override to run scenarios in parallel (set parallel=true).
     * Each scenario runs in its own TestNG data-provider row.
     */
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
