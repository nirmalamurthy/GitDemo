package com.example.automation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.util.concurrent.atomic.AtomicInteger;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> scenarioTest = new ThreadLocal<>();

    // Aggregated counters
    private static AtomicInteger totalScenarios = new AtomicInteger(0);
    private static AtomicInteger passedScenarios = new AtomicInteger(0);
    private static AtomicInteger failedScenarios = new AtomicInteger(0);

    private static ExtentTest summaryTest;

    public synchronized static ExtentReports getExtent() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report/AutomationReport.html");
            spark.loadXMLConfig("src/test/resources/extent-config.xml");
            extent = new ExtentReports();
            extent.attachReporter(spark);

            summaryTest = extent.createTest("Execution Summary");
            summaryTest.info("Execution started");
        }
        return extent;
    }

    public static void createScenarioTest(String name) {
        ExtentTest test = getExtent().createTest(name);
        scenarioTest.set(test);
    }

    public static ExtentTest getScenarioTest() {
        return scenarioTest.get();
    }

    public static void removeScenarioTest() {
        scenarioTest.remove();
    }

    public static void incrementTotalScenarios() {
        totalScenarios.incrementAndGet();
    }

    public static void incrementPassedScenarios() {
        passedScenarios.incrementAndGet();
    }

    public static void incrementFailedScenarios() {
        failedScenarios.incrementAndGet();
    }

    public static void updateSummaryInReport() {
        if (summaryTest == null) return;
        int total = totalScenarios.get();
        int passed = passedScenarios.get();
        int failed = failedScenarios.get();
        double passPct = total == 0 ? 0.0 : (passed * 100.0) / total;
        double failPct = total == 0 ? 0.0 : (failed * 100.0) / total;

        summaryTest.info("Total Scenarios: " + total);
        summaryTest.info("Passed Scenarios: " + passed);
        summaryTest.info("Failed Scenarios: " + failed);
        summaryTest.info(String.format("Pass %%: %.2f", passPct));
        summaryTest.info(String.format("Fail %%: %.2f", failPct));
    }

    public static void flush() {
        updateSummaryInReport();
        if (extent != null) {
            extent.flush();
        }
    }
}
