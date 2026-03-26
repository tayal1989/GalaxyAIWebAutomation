package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * TC05 - SEOMetaTagSteps: Step definitions for TC05_SEOMetaTags.feature
 */
public class SEOMetaTagSteps {

    private final HomePage homePage;

    public SEOMetaTagSteps(ScenarioContext context) {
        this.homePage = context.getHomePage();
    }

    @Then("the page canonical URL should be {string}")
    public void thePageCanonicalUrlShouldBe(String expectedUrl) {
        String actual = homePage.getCanonicalUrl();
        Assert.assertEquals(actual, expectedUrl,
            "Canonical URL mismatch! Expected: '" + expectedUrl + "' but got: '" + actual + "'");
    }

    @Then("the Open Graph title should be {string}")
    public void theOpenGraphTitleShouldBe(String expectedOgTitle) {
        String actual = homePage.getOgTitle();
        Assert.assertEquals(actual, expectedOgTitle,
            "OG title mismatch! Expected: '" + expectedOgTitle + "' but got: '" + actual + "'");
    }

    @Then("the Open Graph description should contain {string}")
    public void theOpenGraphDescriptionShouldContain(String expectedKeyword) {
        String actual = homePage.getOgDescription();
        Assert.assertTrue(actual.contains(expectedKeyword),
            "OG description '" + actual + "' does not contain: '" + expectedKeyword + "'");
    }

    @Then("the Twitter card type should be {string}")
    public void theTwitterCardTypeShouldBe(String expectedCardType) {
        String actual = homePage.getTwitterCard();
        Assert.assertEquals(actual, expectedCardType,
            "Twitter card type mismatch! Expected: '" + expectedCardType + "' but got: '" + actual + "'");
    }

    @Then("the meta description should contain {string}")
    public void theMetaDescriptionShouldContain(String expectedKeyword) {
        String actual = homePage.getMetaDescription();
        Assert.assertFalse(actual.isBlank(), "Meta description should not be empty.");
        Assert.assertTrue(actual.toLowerCase().contains(expectedKeyword.toLowerCase()),
            "Meta description '" + actual + "' does not contain: '" + expectedKeyword + "'");
    }
}
