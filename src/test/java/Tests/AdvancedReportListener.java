package Tests;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class AdvancedReportListener implements ITestListener, ISuiteListener {
    private static final Logger log = LogManager.getLogger(AdvancedReportListener.class);
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTestThread = new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {
        log.info("▶️ TestNG Suite Execution Scope Initiated: " + suite.getName());
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter("reports/AssetMS_MasterReport.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("🏁 Starting Test Method Event Hook: " + result.getMethod().getMethodName());
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        extentTestThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✅ Test Passed cleanly: " + result.getMethod().getMethodName());
        extentTestThread.get().log(Status.PASS, "Test Case Passed Successfully.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("❌ Test Block Failed: " + result.getMethod().getMethodName());
        extentTestThread.get().log(Status.FAIL, "Test Block Failed Encountering Execution Failure: " + result.getThrowable());
    }

    @Override
    public void onFinish(ISuite suite) {
        log.info("💾 Flushing tracking data updates to HTML Report Asset engines.");
        if (extent != null) {
            extent.flush();
        }
    }
}