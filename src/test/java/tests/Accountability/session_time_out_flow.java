package tests.Accountability;

import base.BasePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import listeners.ExtentReportListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.GeneralPage;
import pages.LoginPage;
import pages.accountability.SessionTimeoutPage;
import pages.application.SearchQuestionsPage;
import utils.BrowserUtility;
import utils.DriverManager;
import utils.JsonDataReader;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Listeners(ExtentReportListener.class)
public class session_time_out_flow  {

    WebDriver driver;
    WebDriverWait wait;
    BasePage basePage;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    GeneralPage generalPage;
    SearchQuestionsPage searchQuestionspage;
    SessionTimeoutPage sessiontimeout;

    @BeforeMethod
    public void setupBrowser() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // Open Chrome in Guest mode
        options.addArguments("--guest");

        // Disable Password Manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        // Create ChromeDriver
        driver = new ChromeDriver(options);
        DriverManager.setDriver(driver);

        driver.manage().window().maximize();


        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        basePage = new BasePage(driver);
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        generalPage = new GeneralPage(driver);
        searchQuestionspage = new SearchQuestionsPage(driver);
        sessiontimeout = new SessionTimeoutPage(driver);
    }

    @Test(description = "session_time_out_flow ")
    public void session_time_out_flow_view() {

        String NFW_URL = JsonDataReader.get(0,"NFW_URL");
        String userName = JsonDataReader.get(0,"sankarUsername");
        String password = JsonDataReader.get(0,"sankarPassword");
        String searchHistoryHours = BrowserUtility.RandomUtils.getRandomNumber(1, 200);
        String similarityScore = BrowserUtility.RandomUtils.getRandomNumber(1, 200);
        String Searchhistoryhours = JsonDataReader.get(0,"Searchhistoryhours");
        String Similarityscore = JsonDataReader.get(0,"Similarityscore");
        String SearchhistoryhoursNegativecase = JsonDataReader.get(0,"SearchhistoryhoursNegativecase");
        String SimilarityscoreNegativecase = JsonDataReader.get(0,"SimilarityscoreNegativecase");

        driver.get(NFW_URL);
        ExtentReportListener.getExtentTest().info("Opened NFW application URL.");

        loginPage.LoginIntoApplication(userName, password);
        ExtentReportListener.getExtentTest().info("Entered username and password.");

        loginPage.clickSignIn();
        Assert.assertTrue(generalPage.VerifyReasonsDescription());
        ExtentReportListener.getExtentTest().info("Clicked on Sign In button.");

        sessiontimeout.clickSessionTimeout();
        ExtentReportListener.getExtentTest().info("1. Clicked on Session Timeout.");

        sessiontimeout.clickEdit();
        ExtentReportListener.getExtentTest().info("2. Clicked Edit.");

        sessiontimeout.selectTime("1", "10", "30");
        ExtentReportListener.getExtentTest().info("3. Selected hh=1, mm=10, ss=30.");

        sessiontimeout.clickCancel();
        ExtentReportListener.getExtentTest().info("4. Clicked Cancel.");

        sessiontimeout.clickEdit();
        ExtentReportListener.getExtentTest().info("5. Clicked Edit again.");

        sessiontimeout.selectTime("3", "15", "20");
        ExtentReportListener.getExtentTest().info("6. Selected hh=3, mm=15, ss=20.");

        sessiontimeout.clickSave();
        ExtentReportListener.getExtentTest().pass("7. Clicked Save. Test passed.");




    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}



