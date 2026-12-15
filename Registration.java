
package service;

public class Registration {

    public static User registeredUser;

    public boolean register(String username, String password, String email) {

        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()
                || email == null || email.isEmpty()) {
            return false;
        }

        if (registeredUser != null) {
            return false;
        }

        registeredUser = new User(username, password, email);

        return true;
    }
}
