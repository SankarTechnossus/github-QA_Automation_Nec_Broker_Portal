package tests.Application;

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
import pages.application.PreFiltersPage;
import pages.application.SearchQuestionsPage;
import utils.DriverManager;
import utils.JsonDataReader;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Listeners(ExtentReportListener.class)
public class pre_filters {

    WebDriver driver;
    WebDriverWait wait;
    BasePage basePage;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    GeneralPage generalPage;
    SearchQuestionsPage searchQuestionspage;
    PreFiltersPage prefilter;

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
        prefilter = new PreFiltersPage(driver);

    }

    @Test(description = "pre_filters")
    public void pre_filters_view() {

        String NFW_URL = JsonDataReader.get(0, "NFW_URL");
        String userName = JsonDataReader.get(0, "sankarUsername");
        String password = JsonDataReader.get(0, "sankarPassword");


        driver.get(NFW_URL);
        ExtentReportListener.getExtentTest().info("Opened NFW application URL.");

        loginPage.LoginIntoApplication(userName, password);
        ExtentReportListener.getExtentTest().info("Entered username and password.");

        loginPage.clickSignIn();
        Assert.assertTrue(generalPage.VerifyReasonsDescription());
        ExtentReportListener.getExtentTest().info("Clicked on Sign In button.");

        prefilter.clickPreFilters();
        ExtentReportListener.getExtentTest().info("1. Clicked on Pre-filters menu.");

        Assert.assertTrue(prefilter.getRowCount() > 0);
        ExtentReportListener.getExtentTest().info("2. Table loaded with rows.");

        prefilter.clickNameSort();
        ExtentReportListener.getExtentTest().info("3. Sorted Prefilter Name ascending.");

        prefilter.clickNameSort();
        ExtentReportListener.getExtentTest().info("4. Sorted Prefilter Name descending.");

        prefilter.clickLabelSort();
        ExtentReportListener.getExtentTest().info("5. Clicked Prefilter Label sort.");

        prefilter.clickShowInAppSort();
        ExtentReportListener.getExtentTest().info("6. Clicked Show In-App sort.");

        Assert.assertEquals(prefilter.getRowCount(), 2);
        ExtentReportListener.getExtentTest().info("7. Row count is still 2.");

        Assert.assertTrue(prefilter.isFirstRowToggleDisabled());
        ExtentReportListener.getExtentTest().info("8. Toggle is read-only (disabled).");

        prefilter.clickFirstRowEdit();
        ExtentReportListener.getExtentTest().pass("9. Clicked Edit on first row. Test passed.");



    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}



