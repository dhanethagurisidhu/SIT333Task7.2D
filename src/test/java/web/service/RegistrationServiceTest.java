package web.service;

import org.junit.Assert;
import org.junit.Test;

public class RegistrationServiceTest {

    @Test
    public void testRegisterSuccess() {
        boolean result = RegistrationService.register(
                "Gursharanpreet",
                "Sidhu",
                "guri@example.com",
                "2000-01-01"
        );

        Assert.assertTrue(result);
    }

    @Test
    public void testRegisterFailWhenFirstNameEmpty() {
        boolean result = RegistrationService.register(
                "",
                "Sidhu",
                "guri@example.com",
                "2000-01-01"
        );

        Assert.assertFalse(result);
    }

    @Test
    public void testRegisterFailWhenLastNameEmpty() {
        boolean result = RegistrationService.register(
                "Gursharanpreet",
                "",
                "guri@example.com",
                "2000-01-01"
        );

        Assert.assertFalse(result);
    }

    @Test
    public void testRegisterFailWhenEmailInvalid() {
        boolean result = RegistrationService.register(
                "Gursharanpreet",
                "Sidhu",
                "invalidemail",
                "2000-01-01"
        );

        Assert.assertFalse(result);
    }

    @Test
    public void testRegisterFailWhenDobEmpty() {
        boolean result = RegistrationService.register(
                "Gursharanpreet",
                "Sidhu",
                "guri@example.com",
                ""
        );

        Assert.assertFalse(result);
    }
}