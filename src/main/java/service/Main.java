package service;

public class Main {

    public static void main(String[] args) {

        // Abstraction through interface reference
        UserOperations user = new User();

        Products products = new Products();
        Payment payment = new Payment();

        // Registration
        boolean registered = user.register(
                "Anu", "12345", "anu@gmail.com");

        System.out.println("Registration: " + registered);

        // Login
        boolean loggedIn = user.login("Anu", "12345");

        System.out.println("Login: " + loggedIn);

        if (loggedIn) {

            // Display products
            System.out.println("\nAvailable Products:");

            for (String product : products.getProducts()) {
                System.out.println(product);
            }

            // Payment
            System.out.println();

            payment.makePayment(20000);

            // Logout
            System.out.println("\nLogout: " + user.logout());
        }
    }
}
