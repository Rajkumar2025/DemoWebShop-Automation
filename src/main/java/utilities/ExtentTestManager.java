package utilities;

import com.aventstack.extentreports.ExtentTest;

/**
 * Holds the ExtentTest object for the currently running test, per thread.
 * Use ExtentTestManager.getTest() inside your @Test methods to log custom
 * steps, e.g.:
 *
 *   ExtentTestManager.getTest().log(Status.INFO, "Searched for product");
 */
public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void unload() {
        test.remove();
    }
}