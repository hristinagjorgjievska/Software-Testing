package ui.pages;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ui.support.UserData;


public final class AddUserPage extends UiPage {


    private static final By SAVE = By.cssSelector("button[type='submit']");

    private static final By CANCEL = By.xpath("//button[normalize-space()='Cancel']");

    public AddUserPage(WebDriver webDriver) {
        super(webDriver);

        wait.until(ExpectedConditions.urlContains("/admin/saveSystemUser"));
        visible(SAVE);
    }

    private FormFields form() {
        return new FormFields(webDriver);
    }

    private void fillWithoutEmployee(UserData user) {
        form().select("User Role", user.role());
        form().select("Status", user.status());
        form().type("Username", user.username());
        form().type("Password", user.password());
        form().type("Confirm Password", user.confirmPassword());
    }

    public AddUserPage fill(UserData user) {
        form().choose("Employee Name", "a");
        fillWithoutEmployee(user);
        return this;
    }

    public AddUserPage fillWithTypedEmployee(UserData user, String text) {
        form().type("Employee Name", text);
        fillWithoutEmployee(user);
        return this;
    }

    public String employeeName() {
        return form().value("Employee Name");
    }

    public UsersPage submitValid() {
        click(SAVE);
        visible(By.xpath("//p[contains(@class, 'oxd-text--toast-message')][normalize-space()='Successfully Saved']"));
        return new UsersPage(webDriver);
    }

    public AddUserPage submitInvalid() {
        click(SAVE);
        visible(By.cssSelector(".oxd-input-field-error-message"));
        return this;
    }

    public UsersPage cancel() {
        click(CANCEL);
        return new UsersPage(webDriver);
    }

    public String errorFor(String field) {
        if (!Set.of("User Role", "Employee Name", "Status", "Username", "Password", "Confirm Password").contains(field))
            throw new IllegalArgumentException("Unsupported error field");
        return form().error(field);
    }

    public AddUserPage waitForError(String field, String text) {
        form().waitForError(field, text);
        return this;
    }
}