package com.vtiger.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Features/",
        glue = "com.vtiger.stepdefinitions",
        dryRun = false,
        plugin = {
                "pretty",                        // Console output
                "html:target/cucumber-report.html", // HTML report
                "json:target/cucumber-report.json", // JSON report
                "junit:target/cucumber-report.xml"  // JUnit XML report
        },
        tags = "@xyz"
)
public class TestRunner {


}
