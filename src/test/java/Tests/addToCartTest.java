package Tests;

import com.saucedemo.Pages.addToCart;
import org.testng.annotations.Test;

public class addToCartTest extends LoginPageTest {
    @Test
    public static void addToCart(){
        addToCart add = addToCart.addTocart();

        //Select the first three add to cart buttons
        add.clickAddToCartBtns();

        //Click the shopping cart button
        add.clickCartBtn();

        //Get the prices
        add.logAllPrices();





    }
}
