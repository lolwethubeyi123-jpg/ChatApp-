import com.mycompany.chatapp.Login;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    Login login = new Login();

    // ---------------- USERNAME TESTS ----------------

    @Test
    public void testValidUsername() {

        assertTrue(login.checkUserName("l_w"));
    }

    @Test
    public void testInvalidUsername_NoUnderscore() {

        assertFalse(login.checkUserName("lolwethu"));
    }

    @Test
    public void testInvalidUsername_TooLong() {

        assertFalse(login.checkUserName("lol_wethuuuu"));
    }

    // ---------------- PASSWORD TESTS ----------------

    @Test
    public void testValidPassword() {

        assertTrue(
                login.checkPasswordComplexity("Abcd123!")
        );
    }

    @Test
    public void testInvalidPassword_NoNumber() {

        assertFalse(
                login.checkPasswordComplexity("Abcd!!!!")
        );
    }

    @Test
    public void testInvalidPassword_NoCapitalLetter() {

        assertFalse(
                login.checkPasswordComplexity("abcd123!")
        );
    }

    @Test
    public void testInvalidPassword_NoSpecialCharacter() {

        assertFalse(
                login.checkPasswordComplexity("Abcd1234")
        );
    }

    // ---------------- PHONE NUMBER TESTS ----------------

    @Test
    public void testValidPhoneNumber() {

        assertTrue(
                login.checkCellPhoneNumber("+27638633624")
        );
    }

    @Test
    public void testInvalidPhoneNumber_NoInternationalCode() {

        assertFalse(
                login.checkCellPhoneNumber("0638633624")
        );
    }

    @Test
    public void testInvalidPhoneNumber_WrongLength() {

        assertFalse(
                login.checkCellPhoneNumber("+2763863362")
        );
    }

    // ---------------- REGISTRATION TESTS ----------------

    @Test
    public void testSuccessfulRegistration() {

        String result =
                login.registerUser(
                        "l_w",
                        "Abcd123!",
                        "+27638633624"
                );

        assertEquals(
                "User registered successfully.",
                result
        );
    }

    // ---------------- LOGIN TESTS ----------------

    @Test
    public void testSuccessfulLogin() {

        login.registerUser(
                "l_w",
                "Abcd123!",
                "+27638633624"
        );

        assertTrue(
                login.loginUser("l_w", "Abcd123!")
        );
    }

    @Test
    public void testFailedLogin() {

        login.registerUser(
                "l_w",
                "Abcd123!",
                "+27638633624"
        );

        assertFalse(
                login.loginUser("wrongUser", "wrongPass")
        );
    }

    // ---------------- LOGIN STATUS TESTS ----------------

    @Test
    public void testReturnLoginStatus_Success() {

        login.registerUser(
                "l_w",
                "Abcd123!",
                "+27638633624"
        );

        String message =
                login.returnLoginStatus(true);

        assertEquals(
                "Welcome l_w, it is great to see you again.",
                message
        );
    }

    @Test
    public void testReturnLoginStatus_Failure() {

        String message =
                login.returnLoginStatus(false);

        assertEquals(
                "Username or password incorrect, please try again.",
                message
        );
    }
}