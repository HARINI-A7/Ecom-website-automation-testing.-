package service;

public class User implements UserOperations {

    // Encapsulation: private data members
    private String username;
    private String password;
    private String email;

    // Shared user and session information
    private static User registeredUser;
    private static boolean loggedIn = false;

    // Default constructor
    public User() {
    }

    // Parameterized constructor
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Public getters for controlled data access
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    // Registration module
    @Override
    public boolean register(String username, String password, String email) {

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()
                || email == null || email.trim().isEmpty()) {
            return false;
        }

        if (registeredUser != null) {
            return false;
        }

        registeredUser = new User(username, password, email);

        return true;
    }

    // Login module
    @Override
    public boolean login(String username, String password) {

        loggedIn = false;

        if (registeredUser != null
                && registeredUser.username.equals(username)
                && registeredUser.password.equals(password)) {

            loggedIn = true;
            return true;
        }

        return false;
    }

    // Logout module
    @Override
    public boolean logout() {

        if (loggedIn) {
            loggedIn = false;
            return true;
        }

        return false;
    }

    // Check login status
    public static boolean isLoggedIn() {
        return loggedIn;
    }

    // Reset application state for testing
    static void resetUser() {
        registeredUser = null;
        loggedIn = false;
    }
}
