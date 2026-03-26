package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * TC03 - ModelCarouselSteps: Step definitions for TC03_ModelCarousel.feature
 */
public class ModelCarouselSteps {

    private final HomePage homePage;

    public ModelCarouselSteps(ScenarioContext context) {
        this.homePage = context.getHomePage();
    }

    @Then("the AI model carousel should display the model {string}")
    public void theAiModelCarouselShouldDisplayTheModel(String modelName) {
        Assert.assertTrue(homePage.isModelDisplayedInCarousel(modelName),
            "Model '" + modelName + "' was not found in the AI model carousel.");
    }

    @Then("the section heading {string} should be visible")
    public void theSectionHeadingShouldBeVisible(String heading) {
        Assert.assertTrue(homePage.isLatestAiFeaturesHeadingVisible(),
            "Section heading '" + heading + "' should be visible on the page.");
    }

    @Then("the model carousel should display at least {int} AI models")
    public void theModelCarouselShouldDisplayAtLeastAiModels(int minCount) {
        int actualCount = homePage.getCarouselModelCount();
        Assert.assertTrue(actualCount >= minCount,
            "Expected at least " + minCount + " models in carousel but found: " + actualCount);
    }
}
