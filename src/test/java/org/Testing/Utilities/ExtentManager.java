package org.Testing.Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager 
{
    public static ExtentReports extent;

    public static ExtentReports getExtentReport() 
    {
        String path = System.getProperty("user.dir") + "/ExtentReport/ExtentReport.html";

        ExtentSparkReporter reporter = new ExtentSparkReporter(path);

        reporter.config().setReportName("Facebook Automation Report");
        reporter.config().setDocumentTitle("Test Execution Result");

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Project", "Automation Framework");
        extent.setSystemInfo("Tester", "Sanjeev");

        return extent;
    }
}