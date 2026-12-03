package ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class FormFields extends UiPage {

    FormFields(WebDriver webDriver) {
        super(webDriver);
    }

    //find the field's box by its label
    private static String group(String label){
        return "//label[normalize-space()='" + label + "']/ancestor::div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-input-group ')][1]";
    }

    //in the field with the given label, deletes with Backspace and types new text
    public void type(String label, String value){
        WebElement input = visible(By.xpath(group(label) + "//input"));
        while (!input.getDomProperty("value").isEmpty()){
            input.sendKeys(Keys.BACK_SPACE);
        }
        input.sendKeys(value);
    }

    //opens the dropdown and selects the option (User Role, Status)
    public void select(String label, String option){
        click(By.xpath(group(label) + "//div[contains(@class, 'oxd-select-text')]"));
        click(By.xpath("//div[@role='option'][normalize-space()='" + option + "']"));
    }

    //types part of a name and selects the first suggestion (Employee Name)
    public void choose(String label, String text){
        type(label, text);
        visible(By.xpath("//div[@role='option'][contains(normalize-space(), '" + text + "')][not(contains(., 'Searching'))]"));
        WebElement input = visible(By.xpath(group(label) + "//input"));
        input.sendKeys(Keys.ARROW_DOWN);
        input.sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-autocomplete-dropdown")));
    }

    //reads the red error message under the field
    public String error(String label){
        return visible(By.xpath(group(label) + "//span[contains(@class, 'oxd-input-field-error-message')]")).getText();
    }

    //reads the text currently in the field
    public String value(String label){
        return visible(By.xpath(group(label) + "//input")).getDomProperty("value");
    }

    //reads the selected option in the dropdown
    public String selected(String label){
        return visible(By.xpath(group(label) + "//div[contains(@class, 'oxd-select-text-input')]")).getText();
    }

    //waits until the exact error message appears under the field
    public void waitForError(String label, String text) {
        wait.until(ExpectedConditions.textToBe(
                By.xpath(group(label) + "//span[contains(@class, 'oxd-input-field-error-message')]"), text));
    }
}
