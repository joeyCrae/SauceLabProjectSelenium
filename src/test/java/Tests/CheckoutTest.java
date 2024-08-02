package Tests;

import com.saucedemo.Pages.Checkout;
import org.testng.annotations.Test;

public class CheckoutTest extends AddToCartTest {
    @Test(priority = 2)
    public void checkout(){
        Checkout checkout = Checkout.checkout();

        //Clicking the checkout button
        checkout.clickCheckoutBtn();

        //Clicking the continue button without filling the fields
        checkout.clickContinueBtn();

        //Verifying that a user cannot proceed without filling all the fields
        checkout.verifyUserCannotProceed();

        //Closing the error message to proceed with filling the forms
        checkout.closeErrorMessage();

        //Typing a random first name in the first name field
        checkout.typeFirstName();

        //Typing a random last name in the last name field
        checkout.typeLastName();

        //Typing a random number in the zip code field
        checkout.typeZipCode();

        //Proceeding to checkout preview page
        checkout.clickContinueBtn();
    }
}
