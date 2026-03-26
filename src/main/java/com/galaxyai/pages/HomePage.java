package com.galaxyai.pages;

import com.galaxyai.framework.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * HomePage - Page Object for https://galaxy.ai/
 * Locators are derived from galaxyDOM.html analysis.
 */
public class HomePage extends BasePage {

    private static final ConfigReader config = ConfigReader.getInstance();

    // ---- Page Locators ----

    // H1 headings
    @FindBy(css = "h1 div.text-4xl")
    private WebElement h1HeadingFirst;

    // Primary CTA button - multiple CTAs exist; find any matching text
    @FindBy(xpath = "(//button[contains(normalize-space(),'Get started for free')])[1]")
    private WebElement getStartedButton;

    // Pricing text - Galaxy.ai renders '$15' and '/month' as separate DOM spans,
    // so we target the parent div that visually contains both via JS
    @FindBy(css = "h1 div.mt-4")
    private WebElement pricingTextElement;

    // App Store link
    @FindBy(css = "a[href*='apps.apple.com']")
    private WebElement appStoreLink;

    // Google Play link
    @FindBy(css = "a[href*='play.google.com']")
    private WebElement googlePlayLink;

    // "Latest AI Features" section heading - use partial CSS text match
    @FindBy(xpath = "//h2[contains(.,'Latest AI Features')]")
    private WebElement latestAiFeaturesHeading;

    // Model carousel items — broader selector covering all scrolling carousel spans
    @FindBy(css = "span.text-sm.font-medium.whitespace-nowrap")
    private List<WebElement> modelCarouselItems;

    // Footer brand tagline - use contains(.) to match on full subtree text
    @FindBy(xpath = "//p[contains(.,'Most Powerful AI Platform')]")
    private WebElement footerTagline;

    // Footer social links
    @FindBy(css = "footer a[href*='linkedin.com']")
    private WebElement linkedInLink;

    @FindBy(css = "footer a[href*='youtube.com']")
    private WebElement youTubeLink;

    @FindBy(css = "footer a[href*='x.com']")
    private WebElement twitterLink;

    @FindBy(css = "footer a[href*='facebook.com']")
    private WebElement facebookLink;

    // Footer logo
    @FindBy(css = "footer img[alt='Galaxy Logo']")
    private WebElement footerLogo;

    // Trusted-by section
    @FindBy(xpath = "//h2[contains(text(),'Trusted by')]")
    private WebElement trustedByHeading;

    // ---- Actions / Assertions ----

    public void open() {
        log.info("Opening Galaxy.ai homepage");
        navigateTo(config.getBaseUrl());
    }

    public String getH1Heading() {
        return getText(By.cssSelector("h1 div.text-4xl"));
    }

    public boolean isGetStartedButtonVisible() {
        log.info("Checking 'Get started for free' button visibility");
        return isDisplayed(getStartedButton);
    }

    public boolean isPricingTextVisible() {
        // Galaxy.ai splits "Just $15/month" across nested spans; use JS body text search
        String script = "return document.body.innerText.includes('$15/month') || " +
                        "document.body.innerText.includes('15/month')";
        Object result = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script);
        boolean found = Boolean.TRUE.equals(result);
        log.info("Pricing text visible via JS: {}", found);
        return found;
    }

    public boolean isAppStoreLinkVisible() {
        return isDisplayed(appStoreLink);
    }

    public boolean isGooglePlayLinkVisible() {
        return isDisplayed(googlePlayLink);
    }

    public boolean isLatestAiFeaturesHeadingVisible() {
        return isDisplayed(latestAiFeaturesHeading);
    }

    public boolean isModelDisplayedInCarousel(String modelName) {
        log.info("Checking model '{}' in carousel", modelName);
        // Primary: check via span elements in the animated carousel
        boolean foundInSpans = modelCarouselItems.stream()
                .anyMatch(el -> {
                    try {
                        return el.getText().toLowerCase().contains(modelName.toLowerCase());
                    } catch (Exception e) {
                        return false;
                    }
                });
        if (foundInSpans) return true;
        // Fallback: search full page text via JS (handles split text nodes / lazy render)
        String script = "return document.body.innerText.toLowerCase().includes(arguments[0].toLowerCase())";
        Object result = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script, modelName);
        boolean foundInPage = Boolean.TRUE.equals(result);
        log.info("Model '{}' found via JS body text: {}", modelName, foundInPage);
        return foundInPage;
    }

    public int getCarouselModelCount() {
        return modelCarouselItems.size();
    }

    public boolean isFooterTaglineVisible() {
        return isDisplayed(footerTagline);
    }

    public String getFooterTaglineText() {
        return footerTagline.getText();
    }

    public boolean isFooterLinkPresent(String partialUrl) {
        log.info("Checking footer link containing: {}", partialUrl);
        By locator = By.cssSelector("footer a[href*='" + extractDomain(partialUrl) + "']");
        return isDisplayed(locator);
    }

    public boolean isFooterLogoVisible() {
        return isDisplayed(footerLogo);
    }

    // --- Meta Tag helpers (delegated to BasePage JS utilities) ---

    public String getCanonicalUrl() {
        return getLinkHref("canonical");
    }

    public String getOgTitle() {
        return getMetaPropertyContent("og:title");
    }

    public String getOgDescription() {
        return getMetaPropertyContent("og:description");
    }

    public String getTwitterCard() {
        return getMetaTagContent("twitter:card");
    }

    public String getMetaDescription() {
        return getMetaTagContent("description");
    }

    // ---- Private helpers ----

    private String extractDomain(String url) {
        // e.g. https://www.linkedin.com/company/galaxyai -> linkedin.com
        return url.replaceAll("https?://(www\\.)?", "").split("/")[0];
    }
}
