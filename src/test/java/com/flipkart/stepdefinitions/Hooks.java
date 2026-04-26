package com.flipkart.stepdefinitions;

import com.flipkart.utils.DriverManager;
import com.flipkart.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Cucumber Hooks — run before/after each scenario.
 *
 * Before: launches a fresh browser session.
 * After : captures a screenshot on failure and attaches it to the
 *         ExtentReport, then closes the browser.
 */
public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        log.info("═══════════════════════════════════════════════");
        log.info("▶ START: {}", scenario.getName());
        log.info("  Tags : {}", scenario.getSourceTagNames());
        log.info("═══════════════════════════════════════════════");
        DriverManager.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            log.error("✖ FAILED: {}", scenario.getName());
            byte[] screenshot = ScreenshotUtil.captureScreenshotAsBytes();
            if (screenshot != null) {
                scenario.attach(screenshot, "image/png", "Failure Screenshot — " + scenario.getName());
            }
        } else {
            log.info("✔ PASSED: {}", scenario.getName());
        }

        DriverManager.quitDriver();
        log.info("  Browser closed.\n");
    }
}
