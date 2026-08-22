package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Registered in testng.xml under <listeners>.
 * Must be the FIRST child of <suite>, before any <test> tags:
 *
 * <suite name="DemoWebShopAutomationSuite" verbose="1">
 *     <listeners>
 *         <listener class-name="utilities.ExtentReportListener"/>
 *     </listeners>
 *     <test name="SearchTest"> ... </test>
 * </suite>
 *
 * Requires every test class (via BaseTest) to expose:
 *     public WebDriver getDriver() { return driver; }
 */
public class ExtentReportListener implements ITestListener {

    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        extent = ExtentManager.getInstance();
        System.out.println("[ExtentReportListener] Suite started: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentTest extentTest = extent.createTest(testName);
        ExtentTestManager.setTest(extentTest);
        System.out.println("[ExtentReportListener] Test started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "Test passed");
        System.out.println("[ExtentReportListener] Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentTestManager.getTest();
        test.log(Status.FAIL, result.getThrowable());
        System.out.println("[ExtentReportListener] Test failed: " + result.getMethod().getMethodName());

        WebDriver driver = getDriverFromTest(result.getInstance());

        if (driver != null) {
            String path = captureScreenshot(driver, result.getMethod().getMethodName());
            if (path != null) {
                test.addScreenCaptureFromPath(path);
            }
        } else {
            System.out.println("[ExtentReportListener] No WebDriver found on test instance - "
                    + "make sure your test class extends BaseTest and BaseTest has getDriver().");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().log(Status.SKIP, "Test skipped: "
                + (result.getThrowable() != null ? result.getThrowable().getMessage() : "No reason given"));
        System.out.println("[ExtentReportListener] Test skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[ExtentReportListener] Suite finished. Flushing report...");
        extent.flush();
        System.out.println("[ExtentReportListener] Report available at: " + ExtentManager.getReportPath());
    }

    /**
     * Uses reflection to call getDriver() on the test instance, so this listener
     * works for any test class as long as it (or its BaseTest parent) exposes it.
     */
    private WebDriver getDriverFromTest(Object testInstance) {
        try {
            return (WebDriver) testInstance.getClass().getMethod("getDriver").invoke(testInstance);
        } catch (Exception e) {
            return null;
        }
    }

    private String captureScreenshot(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String screenshotDir = System.getProperty("user.dir") + "/screenshots/";
            Files.createDirectories(Paths.get(screenshotDir));

            String destPath = screenshotDir + testName + "_" + System.currentTimeMillis() + ".png";
            Files.copy(src.toPath(), Paths.get(destPath));
            return destPath;
        } catch (IOException e) {
            System.out.println("[ExtentReportListener] Screenshot capture failed: " + e.getMessage());
            return null;
        }
    }
}