@SEO @Smoke
Feature: SEO and Meta Tags Verification
  As a QA engineer
  I want to verify that all critical SEO meta tags are present
  So that search engine visibility and social sharing are properly configured

  Background:
    Given the browser is launched and Galaxy.ai homepage is open

  @POC
  Scenario: Verify canonical URL meta tag
    When the page has fully loaded
    Then the page canonical URL should be "https://galaxy.ai"

  Scenario: Verify Open Graph title meta tag
    When the page has fully loaded
    Then the Open Graph title should be "Galaxy.ai - The #1 All-in-One AI Platform"

  Scenario: Verify Open Graph description meta tag
    When the page has fully loaded
    Then the Open Graph description should contain "5000+"

  Scenario: Verify Twitter card meta tag is set to "summary_large_image"
    When the page has fully loaded
    Then the Twitter card type should be "summary_large_image"

  Scenario: Verify meta description is present and informative
    When the page has fully loaded
    Then the meta description should contain "all-in-one AI platform"
