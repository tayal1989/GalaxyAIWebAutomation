@PageTitle @Smoke
Feature: Verify Galaxy.ai Page Title
  As a QA engineer
  I want to verify that the Galaxy.ai homepage has the correct page title
  So that SEO and branding are intact

  Background:
    Given the browser is launched and Galaxy.ai homepage is open

  @POC
  Scenario: Verify the browser page title matches expected value
    When the page has fully loaded
    Then the page title should be "Galaxy.ai - The #1 All-in-One AI Platform"

  Scenario: Verify the H1 heading text on the homepage
    When the page has fully loaded
    Then the main heading should contain "Every AI You Need"
