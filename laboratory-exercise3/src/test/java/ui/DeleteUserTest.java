package ui;

import java.util.List;
import org.junit.jupiter.api.*;
import ui.pages.UsersPage;
import ui.support.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("delete")
class DeleteUserTest extends UserTestBase {

    @Test
    void confirmedDeleteRemovesUser() {
        UserData user = UserData.unique();
        createUser(user);
        UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).search().deleteUser(user.username());
        var after = UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).search();
        assertEquals("No Records Found", after.count());
    }

    @Test
    void cancelledDeleteKeepsUser() {
        UserData user = UserData.unique();
        createUser(user);
        UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).search().cancelDelete(user.username());
        var after = UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).search();
        assertEquals(List.of(user.username()), after.usernames());
    }

    @Test
    void deleteRemovesOnlyChosenUser() {
        UserData removed = UserData.unique();
        UserData kept = UserData.unique();
        createUser(removed);
        createUser(kept);
        UsersPage.open(webDriver, baseUrl).filterUsername(removed.username()).search().deleteUser(removed.username());
        assertEquals("No Records Found", UsersPage.open(webDriver, baseUrl).filterUsername(removed.username()).search().count());
        assertEquals(List.of(kept.username()), UsersPage.open(webDriver, baseUrl).filterUsername(kept.username()).search().usernames());
    }
}