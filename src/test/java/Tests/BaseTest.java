package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected String environmentUrl;

    @BeforeSuite(groups = {"Sanity", "Regression"})
    public void masterSuiteSetup()
    {
        System.out.println(">> TestNG Hook Initializing Environment Suite Configuration Boundaries.");
    }


    @BeforeTest(groups = {"Sanity", "Regression"})
    @Parameters({"appUrl"})
    public void targetedTestSetup(@Optional("https://assets-management-sandy.vercel.app/") String appUrl) {
        this.environmentUrl = appUrl;
    }

    @BeforeClass(groups = {"Sanity", "Regression"})
    public void classExecutionPrerequisites() {
        System.out.println(">> Preparing Class Driver Allocations.");
    }

    @BeforeMethod(groups = {"Sanity" , "Regression"})
    @Parameters({"browser"})
    public void driverInstantiationScope(@Optional("Chrome") String browser)
    {
        if(browser.equalsIgnoreCase("chrome"))
        {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }else if (browser.equalsIgnoreCase("edge"))
        {
            driver = new EdgeDriver();
            driver.manage().window().maximize();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(environmentUrl);
    }
    @AfterMethod(groups = {"Sanity", "Regression"})
    public void tearDownDriverSession() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterClass(groups = {"Sanity", "Regression"})
    public void classCleanUp() { System.out.println(">> Class Scopes Complete."); }

    @AfterTest(groups = {"Sanity", "Regression"})
    public void testCleanUp() { System.out.println(">> Test Component Targets Finished."); }

    @AfterSuite(groups = {"Sanity", "Regression"})
    public void masterSuiteTearDown() { System.out.println(">> Framework Shutdown Finished."); }


}
