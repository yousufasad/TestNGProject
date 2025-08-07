package com.framework.reports;

import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ReportsClass {

	public static ExtentSparkReporter html = null;
	public static ExtentReports extent;
    public static ExtentTest logger;

    @BeforeSuite(alwaysRun = true)
    public static void setupReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter(System.getProperty("user.dir") + "//Reports//AutomationTestReport.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Project", "Parabank");
        extent.setSystemInfo("Tester", "Yousuf");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
    }

    public static void startTest(String testName) {
        logger = extent.createTest(testName);
    }

    public static void flushReport() {
        extent.flush();
    }
}