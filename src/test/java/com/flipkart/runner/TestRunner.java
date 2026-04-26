package com.flipkart.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Entry point for the test suite.
 *
 * Tags:
 *   @regression  — full regression suite (default)
 *   @smoke       — quick sanity tests
 *   @login       — login tests only
 *   @search      — search tests only
 *   @cart        — cart tests only
 *   @purchase    — purchase tests only
 *   @wishlist    — wishlist tests only
 *   @negative    — negative / error path tests
 *
 * To run specific tags via CLI:
 *   mvn test -Dcucumber.filter.tags="@smoke"
 */
@CucumberOptions(
        features    = "src/test/resources/features",
        glue        = "com.flipkart.stepdefinitions",
        tags        = "@regression",
        plugin      = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report.html",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome  = true,
        dryRun      = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
