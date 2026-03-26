package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * CommonSteps - Shared step definitions used across all feature files.
 * PicoContainer injects HomePage through the ScenarioContext.
 */
public class CommonSteps {

    private final HomePage homePage;

    public CommonSteps(ScenarioContext context) {
        this.homePage = context.getHomePage();
    }

    @Given("the browser is launched and Galaxy.ai homepage is open")
    public void theBrowserIsLaunchedAndGalaxyAiHomepageIsOpen() {
        homePage.open();
    }

    @When("the page has fully loaded")
    public void thePageHasFullyLoaded() {
        // Implicit: page loaded on navigation; title available signals DOM ready
        Assert.assertFalse(homePage.getPageTitle().isEmpty(), "Page title should not be empty after load");
    }
}
