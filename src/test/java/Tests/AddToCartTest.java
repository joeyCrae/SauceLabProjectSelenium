package Tests;

import com.saucedemo.Pages.AddToCart;
import org.testng.annotations.Test;

public class AddToCartTest extends LoginPageTest {
    @Test(priority = 1)
    public static void addToCart(){
        AddToCart add = AddToCart.addTocart();

        //Verifying the count of the badge number is equal to the specified number
        add.verifyBadgeNumber(3);

        //Click the shopping cart button
        add.clickCartBtn();

        //Verifying that the items and their corresponding prices selected are exactly the ones displaying on the cart page
        add.verifyCartItems();

        //Verifying that only two products remain and the cart count has updated to two
        add.verifyBadgeNumberDecrement(3);
    }
}
