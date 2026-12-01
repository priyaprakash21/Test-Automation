package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class CartPage {

    WebDriver driver;

    By cartButton =
            By.className("shopping_cart_link");

    public CartPage(WebDriver driver) {

        this.driver = driver;
    }

    public void openCart() {

        driver.findElement(cartButton).click();
    }
}