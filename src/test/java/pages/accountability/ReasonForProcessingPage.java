package pages.accountability;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ReasonForProcessingPage extends BasePage {

    public ReasonForProcessingPage (WebDriver driver) {
        super(driver);
    }

    private final By reasonsMenu =
            By.xpath("//a[@href='#/reasons']");

    private final By enabledCheckbox =
            By.xpath("//label[@class='container']");

    private final By searchFilter =
            By.xpath("//input[@placeholder='Search Filter']");

    private final By rowsPerPageDropdown =
            By.xpath("//mat-paginator//mat-select[@role='combobox']");

    private final By nextPageArrow =
            By.xpath("//mat-paginator//button[@aria-label='Next page']");

    private final By previousPageArrow =
            By.xpath("//mat-paginator//button[@aria-label='Previous page']");

    private final By addNewButton =
            By.xpath("//button[normalize-space()='Add New']");
    public void clickReasonForProcessing() {
        wait.until(ExpectedConditions.elementToBeClickable(reasonsMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchFilter));
    }

    public void clickEnabledCheckbox() {
        wait.until(ExpectedConditions.elementToBeClickable(enabledCheckbox)).click();
    }

    public void clickSearchFilter() {
        wait.until(ExpectedConditions.elementToBeClickable(searchFilter)).click();
    }

    public void enterSearchText(String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchFilter)).sendKeys(text);
    }

    public void clearSearchText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchFilter))
                .sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    }

    public void clickRowsPerPageDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(rowsPerPageDropdown)).click();
    }

    public void closeRowsPerPageDropdown() {
        driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
    }

    public void clickNextPageArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(nextPageArrow)).click();
    }

    public void clickPreviousPageArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(previousPageArrow)).click();
    }

    public void clickAddNew() {
        wait.until(ExpectedConditions.elementToBeClickable(addNewButton)).click();
    }

}

