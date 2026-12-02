package ui.support;
import java.time.Duration;
import java.nio.file.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.support.ui.*;

public abstract class UiTest {
    protected WebDriver webDriver;
    protected WebDriverWait wait;
    protected final String baseUrl = System.getProperty("baseUrl", "https://opensource-demo.orangehrmlive.com/").replaceAll("/+$", "");

    @RegisterExtension
    final TestExecutionExceptionHandler evidence = (context, failure) -> {
        if (webDriver != null) {
            try {
                Path folder = Path.of("target", "ui-failures", context.getRequiredTestClass().getSimpleName()
                        + "-" + context.getRequiredTestMethod().getName() + "-" + System.nanoTime());
                Files.createDirectories(folder);
                Files.write(folder.resolve("page.png"), ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.BYTES));
                Files.writeString(folder.resolve("page.html"), webDriver.getPageSource());
                Files.writeString(folder.resolve("url.txt"), webDriver.getCurrentUrl());
            } catch (Exception captureFailure) { failure.addSuppressed(captureFailure); }
        }
        throw failure;
    };

    @BeforeEach
    void startBrowser() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        String browser = System.getProperty("browser", "chrome");
        if (browser.equals("firefox")) {
            var options = new FirefoxOptions();
            if (headless) options.addArguments("-headless");
            options.addPreference("intl.accept_languages", "en-US,en");
            webDriver = new FirefoxDriver(options);
        } else if (browser.equals("chrome")) {
            var options = new ChromeOptions();
            options.addArguments("--lang=en-US", "--disable-dev-shm-usage");
            if (headless) options.addArguments("--headless=new");
            if (!Boolean.parseBoolean(System.getProperty("sandbox", "true"))) options.addArguments("--no-sandbox");
            String binary = System.getProperty("chromeBinary");
            if (binary != null && !binary.isBlank()) options.setBinary(binary);
            webDriver = new ChromeDriver(options);
        } else { throw new IllegalArgumentException("Use chrome or firefox"); }
        webDriver.manage().window().setSize(new Dimension(1365, 900));
        webDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(Long.parseLong(System.getProperty("waitSeconds", "10"))));
    }

    @AfterEach
    void closeBrowser() {
        if (webDriver != null)
            webDriver.quit();
    }
}
