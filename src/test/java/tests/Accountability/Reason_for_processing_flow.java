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




    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}



