
package service;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTest {

    @BeforeMethod
    public void setup() {
        Registration.registeredUser = null;
    }

    @Test
    public void validRegistrationTest() {

        Registration registration = new Registration();

        boolean result = registration.register(
                "Anu", "12345", "anu@gmail.com");

        Assert.assertTrue(result);
    }

    @Test
    public void invalidRegistrationTest() {

        Registration registration = new Registration();

        boolean result = registration.register(
                "", "12345", "anu@gmail.com");

        Assert.assertFalse(result);
    }
}
