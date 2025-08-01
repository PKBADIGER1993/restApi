package com.bookStore;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * Utility class for managing ExtentReports in API tests.
 * Handles report initialization, test creation, and flushing results.
 */
public class ExtentReportUtil {
    private static ExtentReports extent;
    private static ExtentTest test;

    /**
     * Initializes the ExtentReports instance and configures the report settings.
     */
    public static void initReport() {
        if (extent == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("ExtentReport.html");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("BookStore API Test Report");
            sparkReporter.config().setReportName("BookStore API Test Execution");
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
        }
    }

    /**
     * Creates a new test in the report.
     *
     * @param testName The name of the test.
     * @return The ExtentTest instance for the created test.
     */
    public static ExtentTest createTest(String testName) {
        test = extent.createTest(testName);
        return test;
    }

    /**
     * Returns the current ExtentTest instance.
     *
     * @return The current ExtentTest instance.
     */
    public static ExtentTest getTest() {
        return test;
    }

    /**
     * Flushes the report, writing all information to the report file.
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}