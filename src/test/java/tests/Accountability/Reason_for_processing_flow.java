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
import pages.accountability.ReasonForProcessingPage;
import pages.application.SearchQuestionsPage;
import utils.BrowserUtility;
import utils.DriverManager;
import utils.JsonDataReader;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Listeners(ExtentReportListener.class)
public class Reason_for_processing_flow  {

    WebDriver driver;
    WebDriverWait wait;
    BasePage basePage;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    GeneralPage generalPage;
    SearchQuestionsPage searchQuestionspage;
    ReasonForProcessingPage resonforprocessing;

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
        resonforprocessing = new ReasonForProcessingPage(driver);
    }

    @Test(description = "Reason_for_processing_flow ")
    public void Reason_for_processing_flow_view() {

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

        resonforprocessing.clickReasonForProcessing();
        ExtentReportListener.getExtentTest().info("1. Clicked on Reason For Processing.");

        resonforprocessing.clickEnabledCheckbox();
        ExtentReportListener.getExtentTest().info("2. Clicked on Enabled checkbox.");

        resonforprocessing.clickSearchFilter();
        ExtentReportListener.getExtentTest().info("3. Clicked on Search Filter.");

        resonforprocessing.enterSearchText("test");
        ExtentReportListener.getExtentTest().info("4. Typed 'test'.");

        resonforprocessing.clearSearchText();
        ExtentReportListener.getExtentTest().info("5. Removed 'test'.");

        resonforprocessing.enterSearchText("rest");
        ExtentReportListener.getExtentTest().info("6. Typed 'rest'.");

        resonforprocessing.clearSearchText();
        ExtentReportListener.getExtentTest().info("7. Cleared search so all 9 rows show again.");

        resonforprocessing.clickRowsPerPageDropdown();
        resonforprocessing.closeRowsPerPageDropdown();
        ExtentReportListener.getExtentTest().info("8. Clicked Rows per page dropdown.");

        resonforprocessing.clickNextPageArrow();
        ExtentReportListener.getExtentTest().info("9. Clicked next arrow.");

        resonforprocessing.clickPreviousPageArrow();
        ExtentReportListener.getExtentTest().info("10. Clicked previous arrow.");

        resonforprocessing.clickAddNew();
        ExtentReportListener.getExtentTest().pass("11. Clicked Add New. Test passed.");




    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}



