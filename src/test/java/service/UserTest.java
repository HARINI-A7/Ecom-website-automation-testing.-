package service;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserTest {

    UserOperations user;

    @BeforeMethod
    public void setup() {

        User.resetUser();

        user = new User();
    }

    // Test 1: Valid Registration
    @Test
    public void validRegistrationTest() {

        boolean result = user.register(
                "Anu", "12345", "anu@gmail.com");

        Assert.assertTrue(result);
    }

    // Test 2: Invalid Registration
    @Test
    public void invalidRegistrationTest() {

        boolean result = user.register(
                "", "12345", "anu@gmail.com");

        Assert.assertFalse(result);
    }

    // Test 3: Duplicate Registration
    @Test
    public void duplicateRegistrationTest() {

        user.register("Anu", "12345", "anu@gmail.com");

        boolean result = user.register(
                "Rahul", "67890", "rahul@gmail.com");

        Assert.assertFalse(result);
    }

    // Test 4: Valid Login
    @Test
    public void validLoginTest() {

        user.register("Anu", "12345", "anu@gmail.com");

        boolean result = user.login("Anu", "12345");

        Assert.assertTrue(result);
        Assert.assertTrue(User.isLoggedIn());
    }

    // Test 5: Invalid Login
    @Test
    public void invalidLoginTest() {

        user.register("Anu", "12345", "anu@gmail.com");

        boolean result = user.login("Anu", "wrong");

        Assert.assertFalse(result);
        Assert.assertFalse(User.isLoggedIn());
    }

    // Test 6: Login Without Registration
    @Test
    public void loginWithoutRegistrationTest() {

        boolean result = user.login("Anu", "12345");

        Assert.assertFalse(result);
    }

    // Test 7: Valid Logout
    @Test
    public void validLogoutTest() {

        user.register("Anu", "12345", "anu@gmail.com");

        user.login("Anu", "12345");

        boolean result = user.logout();

        Assert.assertTrue(result);
        Assert.assertFalse(User.isLoggedIn());
    }

    // Test 8: Logout Without Login
    @Test
    public void logoutWithoutLoginTest() {

        boolean result = user.logout();

        Assert.assertFalse(result);
    }
}
