package com.example.automation.hooks;

import com.example.automation.reports.ExtentManager;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.*;

public class Hooks {

    // per-scenario counters stored in ThreadLocal for parallel safety
    private static ThreadLocal<Integer> totalSteps = ThreadLocal.withInitial(() -> 0);
    private static ThreadLocal<Integer> passedSteps = ThreadLocal.withInitial(() -> 0);
    private static ThreadLocal<Integer> failedSteps = ThreadLocal.withInitial(() -> 0);
    private static ThreadLocal<Boolean> beforeStepFailed = ThreadLocal.withInitial(() -> false);

    @Before
    public void beforeScenario(Scenario scenario) {
        totalSteps.set(0);
        passedSteps.set(0);
        failedSteps.set(0);
        beforeStepFailed.set(false);

        String testName = "Scenario: " + scenario.getName();
        ExtentManager.createScenarioTest(testName);

        // attach tags (categories)
        try {
            ExtentManager.getScenarioTest().assignCategory(scenario.getSourceTagNames().toArray(new String[0]));
        } catch (Exception e) {
            // ignore if tags not available
        }

        ExtentManager.incrementTotalScenarios();
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        beforeStepFailed.set(scenario.isFailed());
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        totalSteps.set(totalSteps.get() + 1);
        boolean afterFailed = scenario.isFailed();
        boolean wasFailed = beforeStepFailed.get();

        ExtentTest test = ExtentManager.getScenarioTest();
        String stepNumber = "Step " + totalSteps.get();

        if (afterFailed && !wasFailed) {
            failedSteps.set(failedSteps.get() + 1);
            test.log(Status.FAIL, stepNumber + " - failed");
            // If you want a screenshot on step failure, capture and attach:
            // String path = takeScreenshot(); // implement capture method
            // test.addScreenCaptureFromPath(path);
        } else {
            passedSteps.set(passedSteps.get() + 1);
            test.log(Status.PASS, stepNumber + " - passed");
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        int total = totalSteps.get();
        int passed = passedSteps.get();
        int failed = failedSteps.get();

        double passPct = total == 0 ? 0.0 : (passed * 100.0) / total;
        double failPct = total == 0 ? 0.0 : (failed * 100.0) / total;

        ExtentTest test = ExtentManager.getScenarioTest();

        test.info("Total Steps: " + total);
        test.info("Passed Steps: " + passed);
        test.info("Failed Steps: " + failed);
        test.info(String.format("Pass %%: %.2f", passPct));
        test.info(String.format("Fail %%: %.2f", failPct));

        if (scenario.isFailed()) {
            test.fail("Scenario FAILED");
            ExtentManager.incrementFailedScenarios();
        } else {
            test.pass("Scenario PASSED");
            ExtentManager.incrementPassedScenarios();
        }

        ExtentManager.flush();
        ExtentManager.removeScenarioTest();
    }
}
