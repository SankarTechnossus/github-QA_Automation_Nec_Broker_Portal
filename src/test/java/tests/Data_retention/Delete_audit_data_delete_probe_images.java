package tests.Data_retention;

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
import pages.Data_retention.Manual_Execution_page;
import pages.GeneralPage;
import pages.LoginPage;
import pages.application.SearchQuestionsPage;
import utils.BrowserUtility;
import utils.DriverManager;
import utils.JsonDataReader;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Listeners(ExtentReportListener.class)
public class Delete_audit_data_delete_probe_images {

    WebDriver driver;
    WebDriverWait wait;
    BasePage basePage;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    GeneralPage generalPage;
    SearchQuestionsPage searchQuestionspage;
    Manual_Execution_page manualexecutionpage;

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
        manualexecutionpage = new Manual_Execution_page(driver);

    }

    @Test(description = "Delete_audit_data_delete_probe_images")
    public void Delete_audit_data_delete_probe_images_view() {




    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}



