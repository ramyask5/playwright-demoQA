package utils;

import basepackage.Baseclass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.microsoft.playwright.Page;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Listners extends TestListenerAdapter {

    public ExtentSparkReporter htmlReporter;
    public ExtentReports extent;
    public ExtentTest test;

    public void onStart(ITestContext testContext) {
        htmlReporter=new ExtentSparkReporter(System.getProperty("user.dir")+ "./src/main/resources/extentReport/index.html");
        extent=new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setSystemInfo("Name","demoQA");
        extent.setSystemInfo("Environment","https://demoqa.com/automation-practice-form");
        extent.setSystemInfo("User","Ramya");
        htmlReporter.config().setDocumentTitle("Automation Extent Report");
        htmlReporter.config().setReportName(" Test Result ");
        htmlReporter.config().setTheme(Theme.STANDARD);
        try {
            Path path = Paths.get(System.getProperty("user.dir") + "/screenshots");
            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }
        } catch (Exception e) {
            System.out.println("Failed to create screenshots folder: " + e.getMessage());
        }
    }

    public void onTestSuccess(ITestResult tr)    {
        test=extent.createTest(tr.getName());
        test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
        test.pass("Test passed");
        try {
            Baseclass baseTest = (Baseclass) tr.getInstance();
            Page page = baseTest.page;

            if (page != null) {
                String screenshotPath = System.getProperty("user.dir") + "/screenshots/" + tr.getName() + "_success.png";
                page.screenshot(new Page.ScreenshotOptions()
                        .setPath(Paths.get(screenshotPath))
                        .setFullPage(true));

                test.addScreenCaptureFromPath(screenshotPath);
            }
        } catch (Exception e) {
            test.warning("Failed to capture screenshot on success: " + e.getMessage());
        }
    }

    public void onTestFailure(ITestResult tr)    {
        test=extent.createTest(tr.getName());
        test.log(Status.FAIL,MarkupHelper.createLabel(tr.getName(),ExtentColor.RED));
        test.fail(tr.getThrowable());

    }

    public void onTestSkipped(ITestResult tr)    {
        test=extent.createTest(tr.getName());
        test.log(Status.SKIP,MarkupHelper.createLabel(tr.getName(),ExtentColor.ORANGE));
        test.skip("Test skipped");
    }

    public void onFinish(ITestContext testContext)    {
        test.info("Test completed");
        extent.flush();
    }


}
