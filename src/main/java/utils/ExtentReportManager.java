package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    public void onStart(ITestContext context) {
        sparkReporter = new ExtentSparkReporter("C:\\Users\\2480324\\Desktop\\POM_Project\\reports\\eBayToysReport.html");

        sparkReporter.config().setDocumentTitle("eBay Toys Automation Report");
        sparkReporter.config().setReportName("Outdoor Toys Search - Functional Testing");
        sparkReporter.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Computer Name", "localhost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", "Windows 10");
        extent.setSystemInfo("Browser Name", "Chrome");
        extent.setSystemInfo("Project", "POM_Project");
        extent.setSystemInfo("Test Suite", "OutdoorToysSearchTest");
    }

    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.PASS, "Test case PASSED : " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.FAIL, "Test case FAILED : " + result.getName());
        test.log(Status.FAIL, "Failure Reason : " + result.getThrowable());
    }

    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.INFO, "Test case STARTED : " + result.getName());
        test.log(Status.SKIP, "Test case SKIPPED : " + result.getName());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}