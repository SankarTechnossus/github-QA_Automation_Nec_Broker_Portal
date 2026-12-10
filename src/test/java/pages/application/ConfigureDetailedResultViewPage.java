package pages.application;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ConfigureDetailedResultViewPage extends BasePage {

    public ConfigureDetailedResultViewPage (WebDriver driver) {
        super(driver);
    }

    // ---------- XPaths ----------
    private final By configureDetailedResultViewMenu =
            By.xpath("//a[@href='#/configure-views' and normalize-space()='Configure Detailed Result View']");

    private final By searchFilterInput =
            By.xpath("//input[@placeholder='Search Filter']");

    private final By rowsPerPageDropdown =
            By.xpath("//mat-paginator//mat-select[@role='combobox']");

    private final By nextPageButton =
            By.xpath("//mat-paginator//button[@aria-label='Next page']");

    private final By paginatorRangeLabel =
            By.xpath("//div[contains(@class,'mat-mdc-paginator-range-label')]");
    private final By transformersSort =
            By.xpath("//th[contains(@class,'mat-column-transformers')]//div[@role='button']");

    // ---------- Methods ----------
    public void clickConfigureDetailedResultView() {
        wait.until(ExpectedConditions.elementToBeClickable(configureDetailedResultViewMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchFilterInput));
    }

    public void clickSearchFilter() {
        wait.until(ExpectedConditions.elementToBeClickable(searchFilterInput)).click();
    }

    public void enterSearchText(String text) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchFilterInput));
        input.sendKeys(text);
    }

    // clear() often doesn't trigger Angular's change detection, so use keyboard keys
    public void clearSearchText() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchFilterInput));
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    }

    public void clickRowsPerPageDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(rowsPerPageDropdown)).click();
    }

    public void clickNextPageArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(nextPageButton)).click();
    }

    public String getPaginatorRangeText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(paginatorRangeLabel)).getText().trim();
    }
    public void clickRightSideArrow() {
        WebElement arrow = wait.until(ExpectedConditions.presenceOfElementLocated(nextPageButton));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
        } catch (ElementClickInterceptedException e) {
            // fallback if the dropdown overlay is still blocking the arrow
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", arrow);
        }
    }

        public void clickTransformersSort() {
            wait.until(ExpectedConditions.elementToBeClickable(transformersSort)).click();
        }
    }




























