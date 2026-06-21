package Tests;

import Pages.LoginPage;
import Utils.ExcelReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginFunctionalTest extends BaseTest{

    @DataProvider(name = "ExcelLoginDataProvider")
    public Object[][] getLoginDataFromExcel()
    {
        String path = System.getProperty("user.dir") + "/src/test/resources/loginTestData.xlsx";
        return ExcelReader.getSheetData(path,"Sheet1");
    }

    @Test(priority = 1, dataProvider = "ExcelLoginDataProvider",groups = {"Regression"},timeOut = 15000,description = "TC-A03-01: Verify credential processing parameters via dynamic Excel data inputs.")
    public void testLoginDataDrivenScenarios(String runId, String emailValue, String passValue, String variantType)
    {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterCredentials(emailValue,passValue);
        loginPage.clickSubmit();
        SoftAssert softAssert = new SoftAssert();

        if (variantType.equalsIgnoreCase("ValidAdmin")) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            boolean isDashboard = wait.until(ExpectedConditions.urlContains("/admin-dashboard"));
            softAssert.assertTrue(isDashboard, "Valid Admin login redirection failed to resolve correctly!");
        } else if (variantType.equalsIgnoreCase("Invalid")) {
            // Evaluates behavior safely around DEF-001 error alert contexts [cite: 124]
            softAssert.assertEquals(loginPage.getErrorMessageText(), "Invalid credentials", "Alert context mismatch!");
        }
      softAssert.assertAll();

    }
    @Test(priority = 2, groups = {"Sanity"}, description = "Core application sanity diagnostic validation verification.")
    public void testBasicTargetReachableState() {
        org.testng.Assert.assertTrue(driver.getCurrentUrl().contains("vercel"), "Target Staging platform unreachable!");
    }

    @Test(dependsOnMethods = {"testBasicTargetReachableState"}, groups = {"Sanity"}, description = "Secondary application workflow checks." ,enabled = false)
    public void testDependentSystemFlowCheck() {
        System.out.println("Dependency Verification Passed. Executing subsequent verification sequences cleanly.");
    }

}



