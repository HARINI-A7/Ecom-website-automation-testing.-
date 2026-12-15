
package service;

public class Login {

    public static boolean isLoggedIn = false;

    public boolean login(String username, String password) {

        if (Registration.registeredUser != null
                && Registration.registeredUser.username.equals(username)
                && Registration.registeredUser.password.equals(password)) {

            isLoggedIn = true;
            return true;
        }

        return false;
    }
}
