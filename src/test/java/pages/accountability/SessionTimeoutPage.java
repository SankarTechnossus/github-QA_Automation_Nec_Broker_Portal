package pages.accountability;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class SessionTimeoutPage extends BasePage {

    public SessionTimeoutPage(WebDriver driver) {
        super(driver);
    }

    private final By sessionTimeoutMenu =
            By.xpath("//a[@href='#/set-timeout']");

    private final By editButton =
            By.xpath("//div[contains(@class,'button-group')]//button[normalize-space()='Edit']");

    private final By hoursSelect =
            By.xpath("//select[@formcontrolname='hours']");

    private final By minutesSelect =
            By.xpath("//select[@formcontrolname='minutes']");

    private final By secondsSelect =
            By.xpath("//select[@formcontrolname='seconds']");

    private final By cancelButton =
            By.xpath("//div[contains(@class,'button-group')]//button[normalize-space()='Cancel']");

    private final By saveButton =
            By.xpath("//div[contains(@class,'button-group')]//button[normalize-space()='Save']");

    public void clickSessionTimeout() {
        wait.until(ExpectedConditions.elementToBeClickable(sessionTimeoutMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
    }

    public void clickEdit() {
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(hoursSelect));
    }

    public void selectTime(String hh, String mm, String ss) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(hoursSelect))).selectByValue(hh);
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(minutesSelect))).selectByValue(mm);
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(secondsSelect))).selectByValue(ss);
    }

    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
    }


}

