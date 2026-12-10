package pages.accountability;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DeclarationTextPage extends BasePage {

    public DeclarationTextPage (WebDriver driver) {
        super(driver);
    }

    private final By declarationTextMenu =
            By.xpath("//a[@href='#/declaration-text']");

    private final By enabledLabel =
            By.xpath("//label[@class='container']");

    private final By enabledInput =
            By.xpath("//label[@class='container']/input[@type='checkbox']");

    private final By editButton =
            By.xpath("//td//img[@mattooltip='Edit']");

    private final By dialogTitle =
            By.xpath("//h1[normalize-space()='Edit declaration text']");

    private final By declarationTextArea =
            By.xpath("//textarea[@formcontrolname='text']");

    private final By cancelButton =
            By.xpath("//section[contains(@class,'popup')]//button[normalize-space()='Cancel']");

    private final By saveButton =
            By.xpath("//section[contains(@class,'popup')]//button[normalize-space()='Save']");




    public void clickDeclarationText() {
        wait.until(ExpectedConditions.elementToBeClickable(declarationTextMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
    }

    public void disableDeclaration() {
        wait.until(ExpectedConditions.elementToBeClickable(enabledLabel)).click();
        wait.until(ExpectedConditions.elementSelectionStateToBe(enabledInput, false));
    }

    public void enableDeclaration() {
        wait.until(ExpectedConditions.elementToBeClickable(enabledLabel)).click();
        wait.until(ExpectedConditions.elementSelectionStateToBe(enabledInput, true));
    }

    public void clickEdit() {
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(dialogTitle));
    }

    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(dialogTitle));
    }

    public void changeDeclarationText(String text) {
        WebElement area = wait.until(ExpectedConditions.visibilityOfElementLocated(declarationTextArea));
        area.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        area.sendKeys(text);
    }

    public void clickSave() {
        // Save stays disabled until the text is changed
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(dialogTitle));
    }




}

