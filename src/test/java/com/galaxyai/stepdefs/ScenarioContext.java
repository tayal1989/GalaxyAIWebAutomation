package com.galaxyai.stepdefs;

import com.galaxyai.pages.HomePage;

/**
 * ScenarioContext - PicoContainer-managed state container.
 * Holds shared objects (like HomePage) between step definition classes within one scenario.
 * PicoContainer creates one instance per scenario and injects into step def constructors.
 */
public class ScenarioContext {

    private final HomePage homePage;

    public ScenarioContext() {
        this.homePage = new HomePage();
    }

    public HomePage getHomePage() {
        return homePage;
    }
}
