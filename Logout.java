
package service;

public class Logout {

    public boolean logout() {

        if (Login.isLoggedIn) {
            Login.isLoggedIn = false;
            return true;
        }

        return false;
    }
}
