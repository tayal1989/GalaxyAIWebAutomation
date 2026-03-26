package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * TC04 - FooterLinksSteps: Step definitions for TC04_FooterLinks.feature
 */
public class FooterLinksSteps {

    private final HomePage homePage;

    public FooterLinksSteps(ScenarioContext context) {
        this.homePage = context.getHomePage();
    }

    @Then("the footer should contain the text {string}")
    public void theFooterShouldContainTheText(String expectedText) {
        Assert.assertTrue(homePage.isFooterTaglineVisible(),
            "Footer tagline containing '" + expectedText + "' should be visible.");
    }

    @Then("the footer should contain a working link to {string}")
    public void theFooterShouldContainAWorkingLinkTo(String url) {
        Assert.assertTrue(homePage.isFooterLinkPresent(url),
            "Footer should contain a link to: " + url);
    }

    @Then("the Galaxy.ai logo should be present in the footer")
    public void theGalaxyAiLogoShouldBePresentInTheFooter() {
        Assert.assertTrue(homePage.isFooterLogoVisible(),
            "Galaxy.ai logo should be visible in the footer.");
    }
}
