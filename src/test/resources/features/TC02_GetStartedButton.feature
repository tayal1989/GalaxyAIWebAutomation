@GetStarted @Smoke
Feature: Get Started Button Visibility and CTA
  As a QA engineer
  I want to verify the primary call-to-action button is present and clickable
  So that new users can start the signup flow

  Background:
    Given the browser is launched and Galaxy.ai homepage is open

  @POC
  Scenario: Verify "Get started for free" button is visible
    When the page has fully loaded
    Then the "Get started for free" button should be visible on the page

  Scenario: Verify pricing text is visible alongside the CTA
    When the page has fully loaded
    Then the page should display the pricing text "Just $15/month"

  Scenario: Verify App Store and Google Play download links are present
    When the page has fully loaded
    Then the App Store download link should be visible
    And the Google Play download link should be visible
