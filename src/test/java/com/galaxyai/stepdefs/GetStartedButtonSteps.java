package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * TC02 - GetStartedButtonSteps: Step definitions for TC02_GetStartedButton.feature
 */
public class GetStartedButtonSteps {

    private final HomePage homePage;

    public GetStartedButtonSteps(ScenarioContext context) {
        this.homePage = context.getHomePage();
    }

    @Then("the {string} button should be visible on the page")
    public void theButtonShouldBeVisibleOnThePage(String buttonText) {
        Assert.assertTrue(homePage.isGetStartedButtonVisible(),
            "Expected button '" + buttonText + "' to be visible but it was not found.");
    }

    @Then("the page should display the pricing text {string}")
    public void thePageShouldDisplayThePricingText(String pricingText) {
        Assert.assertTrue(homePage.isPricingTextVisible(),
            "Pricing text '" + pricingText + "' should be visible on homepage.");
    }

    @Then("the App Store download link should be visible")
    public void theAppStoreDownloadLinkShouldBeVisible() {
        Assert.assertTrue(homePage.isAppStoreLinkVisible(),
            "App Store download link should be visible on the homepage.");
    }

    @And("the Google Play download link should be visible")
    public void theGooglePlayDownloadLinkShouldBeVisible() {
        Assert.assertTrue(homePage.isGooglePlayLinkVisible(),
            "Google Play download link should be visible on the homepage.");
    }
}
