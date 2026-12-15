
package service;

public class Payment {

    public boolean makePayment(double amount) {

        if (Login.isLoggedIn && amount > 0) {
            System.out.println("Payment Successful!");
            System.out.println("Amount: Rs. " + amount);

            return true;
        }

        System.out.println("Payment Failed!");
        return false;
    }
}
