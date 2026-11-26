package base;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.LoginPage;
import utils.DriverFactory;
import utils.ExtentManager;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void initReports() {
        ExtentManager.getExtentReports();
    }

    @BeforeMethod
    public void setup(Method method) {
        ExtentManager.createTest(method.getName(), "Automated test: " + method.getName());
        driver = DriverFactory.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAsAdmin();
        if (ExtentManager.getTest() != null) {
            ExtentManager.getTest().log(Status.INFO, "Logged into OrangeHRM as Admin");
        }
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (ExtentManager.getTest() != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                ExtentManager.getTest().log(Status.FAIL, "Test Failed: " + result.getThrowable());
            } else if (result.getStatus() == ITestResult.SKIP) {
                ExtentManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getThrowable());
            } else {
                ExtentManager.getTest().log(Status.PASS, "Test Passed");
            }
        }
        DriverFactory.quitDriver();
    }

    @AfterSuite
    public void flushReports() {
        ExtentManager.flushReports();
    }
}
