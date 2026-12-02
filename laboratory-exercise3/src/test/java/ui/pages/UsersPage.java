package ui.pages;

import java.util.List;
import java.util.regex.Pattern;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class UsersPage extends UiPage {
    private static final By ADD = By.xpath("//button[normalize-space()='Add']");
    private static final By SEARCH = By.xpath("//button[normalize-space()='Search']");
    private static final By RESET = By.xpath("//button[normalize-space()='Reset']");
    private static final By COUNT = By.xpath("//span[contains(normalize-space(), 'Found')]");
    private static final By ROWS = By.cssSelector(".oxd-table-body .oxd-table-card");
    private static final By DIALOG = By.cssSelector(".orangehrm-dialog-popup");

    public UsersPage(WebDriver webDriver) {
        super(webDriver);
        wait.until(ExpectedConditions.urlContains("/admin/viewSystemUsers"));
        wait.until(ExpectedConditions.textMatches(COUNT, Pattern.compile("\\(\\d+\\) Records? Found")));
    }

    public static UsersPage open(WebDriver webDriver, String baseUrl) {
        webDriver.get(baseUrl + "/web/index.php/admin/viewSystemUsers");
        return new UsersPage(webDriver);
    }

    private FormFields form() {
        return new FormFields(webDriver);
    }

    public AddUserPage add() {
        click(ADD);
        return new AddUserPage(webDriver);
    }

    public UsersPage filterUsername(String username) {
        form().type("Username", username);
        return this;
    }

    public UsersPage filterRole(String role) {
        form().select("User Role", role);
        return this;
    }

    public UsersPage filterStatus(String status) {
        form().select("Status", status);
        return this;
    }

    public UsersPage filterEmployee(String employee) {
        form().choose("Employee Name", employee);
        return this;
    }

    private UsersPage clickAndWaitForNewResult(By button) {
        String before = count();
        click(button);
        wait.ignoring(StaleElementReferenceException.class)
                .until(d -> !d.findElement(COUNT).getText().equals(before));
        return this;
    }

    public UsersPage search() {
        return clickAndWaitForNewResult(SEARCH);
    }

    public UsersPage reset() {
        return clickAndWaitForNewResult(RESET);
    }

    public String count() {
        return visible(COUNT).getText();
    }

    public List<String> usernames() {
        return webDriver.findElements(ROWS).stream()
                .map(row -> row.findElements(By.cssSelector("div[role='cell']")).get(1).getText()).toList();
    }

    public String role(String username) {
        return cell(username, 3);
    }

    public String status(String username) {
        return cell(username, 5);
    }

    private String row(String username) {
        return "//div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-table-card ')][.//div[@role='cell'][normalize-space()='" + username + "']]";
    }

    private String cell(String username, int position) {
        return visible(By.xpath(row(username) + "//div[@role='cell'][" + position + "]")).getText();
    }

    public String filterValue(String label) {
        return form().value(label);
    }

    public String filterSelection(String label) {
        return form().selected(label);
    }

    public void deleteUser(String username) {
        click(By.xpath(row(username) + "//i[contains(@class, 'bi-trash')]/parent::button"));
        click(By.xpath("//button[normalize-space()='Yes, Delete']"));
        visible(By.xpath("//p[contains(@class, 'oxd-text--toast-message')][normalize-space()='Successfully Deleted']"));
    }

    public void cancelDelete(String username) {
        click(By.xpath(row(username) + "//i[contains(@class, 'bi-trash')]/parent::button"));
        click(By.xpath("//button[normalize-space()='No, Cancel']"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(DIALOG));
    }

    public void deleteIfPresent(String username) {
        filterUsername(username).search();
        if (usernames().contains(username)){
            deleteUser(username);
        }
    }
}