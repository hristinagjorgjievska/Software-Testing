package ui.support;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import ui.pages.AddUserPage;
import ui.pages.UsersPage;

public abstract class UserTestBase extends LoggedInTest {
    private final List<String> ownUsernames = new ArrayList<>();

    @AfterEach
    void deleteOwnUsers() {
        for (String username : ownUsernames) {
            UsersPage.open(webDriver, baseUrl).deleteIfPresent(username);
        }
    }

    protected UserData track(UserData user) {
        if (!user.username().startsWith(UserData.PREFIX)){
            throw new IllegalArgumentException("Only users created by tests may be deleted");
        }
        ownUsernames.add(user.username());
        return user;
    }

    protected String createUser(UserData user) {
        track(user);
        AddUserPage form = UsersPage.open(webDriver, baseUrl).add().fill(user);
        String employee = form.employeeName();
        form.submitValid();
        return employee;
    }
}