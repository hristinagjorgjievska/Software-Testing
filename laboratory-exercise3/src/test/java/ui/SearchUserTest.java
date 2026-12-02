package ui;

import java.util.List;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ui.pages.UsersPage;
import ui.support.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("search")
class SearchUserTest extends UserTestBase {
    private UserData user;
    private String employee;

    @BeforeEach
    void createOwnUser() {
        user = UserData.unique().withRole("Admin").withStatus("Enabled");
        employee = createUser(user);
    }

    @Test
    void findsUserByUsername() {
        var users = UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).search();
        assertEquals(List.of(user.username()), users.usernames());
        assertEquals("Admin", users.role(user.username()));
        assertEquals("Enabled", users.status(user.username()));
    }

    @Test
    void unknownUsernameShowsNoRecords() {
        var users = UsersPage.open(webDriver, baseUrl).filterUsername(UserData.unique().username()).search();
        assertEquals("No Records Found", users.count());
    }

    @ParameterizedTest
    @CsvSource({"Admin, true",
                "ESS, false"})
    void roleFilter(String role, boolean found) {
        var users = UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).filterRole(role).search();
        assertEquals(found, users.usernames().contains(user.username()));
    }

    @ParameterizedTest
    @CsvSource({"Enabled, true",
                "Disabled, false"})
    void statusFilter(String status, boolean found) {
        var users = UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).filterStatus(status).search();
        assertEquals(found, users.usernames().contains(user.username()));
    }

    @Test
    void employeeFilterIncludesUser() {
        var users = UsersPage.open(webDriver, baseUrl).filterEmployee(employee).search();
        assertTrue(users.usernames().contains(user.username()));
    }

    @Test
    void resetClearsFilters() {
        var users = UsersPage.open(webDriver, baseUrl).filterUsername(user.username()).filterRole("Admin").search();
        users.reset();
        assertEquals("", users.filterValue("Username"));
        assertEquals("-- Select --", users.filterSelection("User Role"));
    }
}