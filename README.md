# Automation Extent Report - Sample Project

This sample Maven project demonstrates generating per-scenario ExtentReports (Extent Spark)
with Cucumber JVM.

How to run:
- Build & run all tests:
  mvn test

- Run only scenarios with @smoke tag:
  mvn -Dtest=*Runner test -Dcucumber.filter.tags="@smoke"

After the run, open:
target/extent-report/AutomationReport.html
