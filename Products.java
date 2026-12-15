
package service;

import java.util.ArrayList;
import java.util.List;

public class Products {

    public List<String> getProducts() {

        List<String> products = new ArrayList<>();

        products.add("Laptop - Rs. 50000");
        products.add("Mobile - Rs. 20000");
        products.add("Headphones - Rs. 1500");
        products.add("Keyboard - Rs. 1000");

        return products;
    }
}
