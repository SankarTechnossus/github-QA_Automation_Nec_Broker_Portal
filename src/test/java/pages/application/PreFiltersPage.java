package pages.application;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PreFiltersPage extends BasePage {

    public PreFiltersPage (WebDriver driver) {
        super(driver);
    }
    private final By preFiltersMenu =
            By.xpath("//a[@href='#/prefilters']");

    private final By tableRows =
            By.xpath("//table//tbody/tr");

    private final By nameSort =
            By.xpath("//th[contains(@class,'mat-column-name')]//div[@role='button']");

    private final By labelSort =
            By.xpath("//th[contains(@class,'mat-column-displayName')]//div[@role='button']");

    private final By showInAppSort =
            By.xpath("//th[contains(@class,'mat-column-isEnabled')]//div[@role='button']");

    private final By firstRowToggle =
            By.xpath("(//td[contains(@class,'mat-column-isEnabled')]//input[@type='checkbox'])[1]");

    private final By firstRowEdit =
            By.xpath("(//td[contains(@class,'mat-column-action')]//img[@mattooltip='Edit'])[1]");

    public void clickPreFilters() {
        wait.until(ExpectedConditions.elementToBeClickable(preFiltersMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
    }

    public int getRowCount() {
        return driver.findElements(tableRows).size();
    }

    public void clickNameSort() {
        wait.until(ExpectedConditions.elementToBeClickable(nameSort)).click();
    }

    public void clickLabelSort() {
        wait.until(ExpectedConditions.elementToBeClickable(labelSort)).click();
    }

    public void clickShowInAppSort() {
        wait.until(ExpectedConditions.elementToBeClickable(showInAppSort)).click();
    }

    public boolean isFirstRowToggleDisabled() {
        return !wait.until(ExpectedConditions.presenceOfElementLocated(firstRowToggle)).isEnabled();
    }

    public void clickFirstRowEdit() {
        wait.until(ExpectedConditions.elementToBeClickable(firstRowEdit)).click();
    }



}

