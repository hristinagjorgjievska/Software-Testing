package ui.support;

import org.junit.jupiter.api.BeforeEach;
import ui.pages.LoginPage;

public abstract class LoggedInTest extends UiTest {

    @BeforeEach
    void login() {
        LoginPage.open(webDriver, baseUrl).login("Admin", "admin123");
    }
}