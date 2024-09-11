package Tests;

import com.codeborne.selenide.SelenideElement;
import com.saucedemo.Pages.Checkout;
import com.saucedemo.Pages.CheckoutOverview;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.$;

public class CheckoutOverviewTest extends CheckoutTest {

    @Test(priority = 3)
    public void checkoutOverviewTest(){
        CheckoutOverview checkoutOverview = CheckoutOverview.checkoutOverview();

        //Printing the total price as a double
        System.out.println("Item total: $" + checkoutOverview.itemTotal());

        //Summing all the cards and returning a double price in console
        System.out.println("Sum of all card prices: $" + checkoutOverview.sumOfItems());

        //Verifying that itemTotal() and sumOfItems() are equal
        checkoutOverview.verifySumAndItemTotal();

        //Verifying that sumOfTaxAndItemTotal() and totalAmount() are equal
        checkoutOverview.verifyTotalAmountAndSum();

        //Clicking the finish button to complete order
        checkoutOverview.clickFinishBtn();

        //Verifying that the complete order page is in focus
        checkoutOverview.verifyOrderCompletion();

        //Verifying that the badge number does not display
        checkoutOverview.verifyBadgeNumberDisappears();
    }

}
