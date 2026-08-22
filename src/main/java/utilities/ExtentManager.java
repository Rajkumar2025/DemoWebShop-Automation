package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Creates and holds a single ExtentReports instance for the whole test run.
 * Called by ExtentReportListener - you should not need to call this directly
 * from your test classes.
 */
public class ExtentManager {

    private static ExtentReports extent;
    private static String reportPath;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            extent = createInstance();
        }
        return extent;
    }

    private static ExtentReports createInstance() {
        String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
        reportPath = System.getProperty("user.dir") + "/reports/ExtentReport_" + timestamp + ".html";

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("DemoWebShopAutomation Report");
        sparkReporter.config().setReportName("Test Execution Report");
        sparkReporter.config().setEncoding("utf-8");

        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(sparkReporter);

        // System / environment info shown at the top of the report
        extentReports.setSystemInfo("Project", "DemoWebShopAutomation");
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
        extentReports.setSystemInfo("User", System.getProperty("user.name"));

        System.out.println("[ExtentManager] Report will be generated at: " + reportPath);

        return extentReports;
    }

    public static String getReportPath() {
        return reportPath;
    }
}