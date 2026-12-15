
package service;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest {

    @Test
    public void displayProductsTest() {

        Products products = new Products();

        Assert.assertNotNull(products.getProducts());
    }

    @Test
    public void checkProductsCountTest() {

        Products products = new Products();

        Assert.assertEquals(products.getProducts().size(), 4);
    }
}
