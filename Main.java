
package service;

public class Main {

    public static void main(String[] args) {

        Registration registration = new Registration();
        Login login = new Login();
        Products products = new Products();
        Payment payment = new Payment();
        Logout logout = new Logout();

        // Registration
        boolean registered = registration.register(
                "Anu", "12345", "anu@gmail.com");

        System.out.println("Registration: " + registered);

        // Login
        boolean loggedIn = login.login("Anu", "12345");

        System.out.println("Login: " + loggedIn);

        // Products
        if (loggedIn) {
            System.out.println("Available Products:");

            for (String product : products.getProducts()) {
                System.out.println(product);
            }

            // Payment
            payment.makePayment(20000);

            // Logout
            System.out.println("Logout: " + logout.logout());
        }
    }
}
