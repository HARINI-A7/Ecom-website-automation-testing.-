package service;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductsTest {

    // Test 1: Check Product List
    @Test
    public void displayProductsTest() {

        Products products = new Products();

        List<String> result = products.getProducts();

        Assert.assertNotNull(result);
    }

    // Test 2: Check Product Count
    @Test
    public void checkProductsCountTest() {

        Products products = new Products();

        List<String> result = products.getProducts();

        Assert.assertEquals(result.size(), 4);
    }

    // Test 3: Check Product Details
    @Test
    public void checkProductDetailsTest() {

        Products products = new Products();

        List<String> result = products.getProducts();

        Assert.assertTrue(
                result.contains("Laptop - Rs. 50000"));

        Assert.assertTrue(
                result.contains("Mobile - Rs. 20000"));
    }
}
