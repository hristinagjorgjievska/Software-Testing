package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class LoginPage extends UiPage{

    private static final By SUBMIT = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver webDriver){
        super(webDriver);
        visible(SUBMIT);
    }

    public static LoginPage open(WebDriver webDriver, String baseUrl){
        webDriver.get(baseUrl + "/web/index.php/auth/login");
        return new LoginPage(webDriver);
    }

    public void login(String username, String password){
        type(By.name("username"), username);
        type(By.name("password"), password);
        click(SUBMIT);

        wait.until(ExpectedConditions.urlContains("/dashboard"));
    }
}
