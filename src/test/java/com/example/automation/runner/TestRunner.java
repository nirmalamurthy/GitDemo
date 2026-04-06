package com.example.automation.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.example.automation.steps", "com.example.automation.hooks"},
    plugin = {"pretty"},
    monochrome = true
)
public class TestRunner {
    // empty - used by Maven / JUnit to kick off Cucumber
}
