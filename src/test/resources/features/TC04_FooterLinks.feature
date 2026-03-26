@Footer @Regression
Feature: Footer Content and Social Links
  As a QA engineer
  I want to verify the footer displays correct brand text and social links
  So that brand identity and navigation remain consistent

  Background:
    Given the browser is launched and Galaxy.ai homepage is open

  @POC
  Scenario: Verify footer brand tagline text
    When the page has fully loaded
    Then the footer should contain the text "The Most Powerful AI Platform on the Planet"

  Scenario Outline: Verify social media link "<platform>" is present in the footer
    When the page has fully loaded
    Then the footer should contain a working link to "<url>"

    Examples:
      | platform  | url                                       |
      | LinkedIn  | https://www.linkedin.com/company/galaxyai |
      | YouTube   | https://www.youtube.com/@Galaxy-dot-ai    |
      | Twitter   | https://x.com/GalaxyAI__                 |
      | Facebook  | https://www.facebook.com/GalaxyAI        |

  Scenario: Verify Galaxy.ai logo is visible in the footer
    When the page has fully loaded
    Then the Galaxy.ai logo should be present in the footer
