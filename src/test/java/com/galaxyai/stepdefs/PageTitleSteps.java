package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * TC01 - PageTitleSteps: Step definitions for TC01_PageTitle.feature
 */
public class PageTitleSteps {

    private final HomePage homePage;

    public PageTitleSteps(ScenarioContext context) {
        this.homePage = context.getHomePage();
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitle) {
        String actualTitle = homePage.getPageTitle();
        Assert.assertEquals(actualTitle, expectedTitle,
            "Page title mismatch! Expected: '" + expectedTitle + "' but got: '" + actualTitle + "'");
    }

    @Then("the main heading should contain {string}")
    public void theMainHeadingShouldContain(String expectedHeading) {
        String actualHeading = homePage.getH1Heading();
        Assert.assertTrue(actualHeading.contains(expectedHeading),
            "H1 heading '" + actualHeading + "' does not contain expected text: '" + expectedHeading + "'");
    }
}
