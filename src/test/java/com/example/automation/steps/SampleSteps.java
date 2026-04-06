package com.example.automation.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.Assert.*;

public class SampleSteps {

    @Given("I have a working system")
    public void i_have_a_working_system() {
        // setup if needed
    }

    @When("I perform a successful action")
    public void i_perform_a_successful_action() {
        // successful step (no exception)
    }

    @Then("I should see success")
    public void i_should_see_success() {
        assertTrue(true);
    }

    @When("I perform a failing action")
    public void i_perform_a_failing_action() {
        // simulate a failure
        throw new RuntimeException("Simulated failure in step");
    }

    @Then("I should see failure")
    public void i_should_see_failure() {
        // unreachable for failing scenario
    }
}
