package ui;

import java.util.List;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ui.pages.UsersPage;
import ui.support.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("add")
class AddUserTest extends UserTestBase {

    @ParameterizedTest
    @CsvSource({"Admin, Enabled",
                "ESS, Disabled" })
    void savedUserAppearsInList(String role, String status) {
        UserData user = track(UserData.unique().withRole(role).withStatus(status));

        var users = UsersPage.open(webDriver, baseUrl).add().fill(user).submitValid()
                .filterUsername(user.username()).search();

        assertEquals(List.of(user.username()), users.usernames());
        assertEquals(role, users.role(user.username()));
        assertEquals(status, users.status(user.username()));
    }

    @Test
    void emptyFormMarksFieldsRequired() {
        var form = UsersPage.open(webDriver, baseUrl).add().submitInvalid();
        for (String field : List.of("User Role", "Employee Name", "Status", "Username", "Password")){
            assertEquals("Required", form.errorFor(field), field);
        }
    }

    @ParameterizedTest
    @CsvSource({"abc, Should be at least 5 characters",
                "Admin, Already exists"})
    void rejectsInvalidUsername(String username, String message) {
        UserData user = UserData.unique().withUsername(username);
        var form = UsersPage.open(webDriver, baseUrl).add().fill(user).submitInvalid()
                .waitForError("Username", message);

        assertEquals(message, form.errorFor("Username"));
    }

    @ParameterizedTest
    @CsvSource({"ab1, Should have at least 7 characters",
                "abcdefgh, Your password must contain minimum 1 number"})
    void rejectsWeakPassword(String password, String message) {
        UserData user = track(UserData.unique().withPassword(password));
        var form = UsersPage.open(webDriver, baseUrl).add().fill(user).submitInvalid();

        assertEquals(message, form.errorFor("Password"));
    }

    @Test
    void rejectsDifferentConfirmPassword() {
        UserData user = track(UserData.unique().withConfirmPassword("DifferentPassword233215"));
        var form = UsersPage.open(webDriver, baseUrl).add().fill(user).submitInvalid();

        assertEquals("Passwords do not match", form.errorFor("Confirm Password"));
    }

    @Test
    void rejectsEmployeeNotChosenFromList() {
        UserData user = track(UserData.unique());
        var form = UsersPage.open(webDriver, baseUrl).add().fillWithTypedEmployee(user, "NoSuchEmployeeXyz").submitInvalid();

        assertEquals("Invalid", form.errorFor("Employee Name"));
    }

    @Test
    void cancelDoesNotCreateUser() {
        UserData user = track(UserData.unique());
        var users = UsersPage.open(webDriver, baseUrl).add().fill(user).cancel()
                .filterUsername(user.username()).search();

        assertEquals("No Records Found", users.count());
    }
}