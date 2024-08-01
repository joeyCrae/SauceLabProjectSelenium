package Tests;

import com.saucedemo.Pages.Checkout;
import org.testng.annotations.Test;

public class checkoutTest extends addToCartTest{
    @Test
    public void checkout(){
        Checkout checkout = Checkout.checkout();

        //Clicking the checkout button
        checkout.clickCheckoutBtn();

        //Typing a random first name in the first name field
        checkout.typeFirstName();

        //Typing a random last name in the last name field
        checkout.typeLastName();
    }
}
