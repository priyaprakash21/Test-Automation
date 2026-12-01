package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductPage;

public class AddToCartTest
        extends BaseTest {

    @Test
    public void addToCart() {

        ProductPage product =
                new ProductPage(driver);

        product.addProduct();
    }
}