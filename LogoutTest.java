
package service;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest {

    @BeforeMethod
    public void setup() {

        Registration.registeredUser = null;
        Login.isLoggedIn = false;

        Registration registration = new Registration();
        registration.register("Anu", "12345", "anu@gmail.com");

        Login login = new Login();
        login.login("Anu", "12345");
    }

    @Test
    public void logoutTest() {

        Logout logout = new Logout();

        boolean result = logout.logout();

        Assert.assertTrue(result);
    }

    @Test
    public void checkSessionAfterLogoutTest() {

        Logout logout = new Logout();

        logout.logout();

        Assert.assertFalse(Login.isLoggedIn);
    }
}
