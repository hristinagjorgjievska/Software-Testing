package ui.pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public abstract class UiPage {
    protected final WebDriver webDriver;
    protected final WebDriverWait wait;

    protected UiPage(WebDriver driver) {
        this.webDriver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(System.getProperty("waitSeconds", "15"))));
    }

    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected void type(By by, String value) {
        WebElement e = visible(by);
        e.clear();
        e.sendKeys(value);
    }

    protected void click(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }
}