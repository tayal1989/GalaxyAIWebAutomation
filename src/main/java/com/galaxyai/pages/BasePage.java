package com.galaxyai.pages;

import com.galaxyai.framework.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * BasePage - Abstract base for all Page Objects.
 * Provides reusable, fluent Selenium helper methods.
 * All page objects extend this class.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final Logger log;

    private static final int DEFAULT_WAIT_SEC = 20;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT_SEC));
        this.log = LogManager.getLogger(getClass());
        PageFactory.initElements(driver, this);
    }

    // --- Navigation ---

    public void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        driver.get(url);
    }

    // --- Waits ---

    public WebElement waitForVisible(By locator) {
        log.debug("Waiting for element to be visible: {}", locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        log.debug("Waiting for element to be clickable: {}", locator);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // --- Element Actions ---

    public void click(By locator) {
        log.info("Clicking element: {}", locator);
        waitForClickable(locator).click();
    }

    public String getText(By locator) {
        String text = waitForVisible(locator).getText().trim();
        log.debug("getText({}) => '{}'", locator, text);
        return text;
    }

    public boolean isDisplayed(By locator) {
        try {
            boolean displayed = driver.findElement(locator).isDisplayed();
            log.debug("isDisplayed({}) => {}", locator, displayed);
            return displayed;
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            log.warn("Element not found: {}", locator);
            return false;
        }
    }

    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    // --- JavaScript Utilities ---

    public String getMetaTagContent(String name) {
        String script = String.format(
            "return document.querySelector('meta[name=\"%s\"]')?.getAttribute('content') || ''", name);
        return (String) ((JavascriptExecutor) driver).executeScript(script);
    }

    public String getMetaPropertyContent(String property) {
        String script = String.format(
            "return document.querySelector('meta[property=\"%s\"]')?.getAttribute('content') || ''", property);
        return (String) ((JavascriptExecutor) driver).executeScript(script);
    }

    public String getLinkHref(String rel) {
        String script = String.format(
            "return document.querySelector('link[rel=\"%s\"]')?.getAttribute('href') || ''", rel);
        return (String) ((JavascriptExecutor) driver).executeScript(script);
    }

    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // --- Page Info ---

    public String getPageTitle() {
        String title = driver.getTitle();
        log.info("Page title: '{}'", title);
        return title;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
