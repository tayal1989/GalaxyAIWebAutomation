@ModelCarousel @Regression
Feature: AI Model Carousel Display
  As a QA engineer
  I want to verify that the AI model carousel is displayed with key models
  So that users can see the breadth of AI tools available

  Background:
    Given the browser is launched and Galaxy.ai homepage is open

  Scenario Outline: Verify AI model "<model>" is displayed in the model carousel
    When the page has fully loaded
    Then the AI model carousel should display the model "<model>"

    Examples:
      | model     |
      | GPT       |
      | Claude    |
      | Gemini    |
      | DeepSeek  |
      | Flux      |

  @POC
  Scenario: Verify the "Latest AI Features" section heading is present
    When the page has fully loaded
    Then the section heading "Latest AI Features" should be visible

  Scenario: Verify model count - more than 5 models shown
    When the page has fully loaded
    Then the model carousel should display at least 5 AI models
