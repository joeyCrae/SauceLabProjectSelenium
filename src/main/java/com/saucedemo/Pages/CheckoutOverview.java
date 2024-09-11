package com.saucedemo.Pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CheckoutOverview {

    public static CheckoutOverview checkoutOverview(){
        return new CheckoutOverview();
    }
    AddToCart addToCart = new AddToCart();

    //Getting the item total price as string and parsing it to a double
    public Double itemTotal(){
        SelenideElement item_total = $x("//div[@class=\"summary_subtotal_label\"]");
        return Double.parseDouble(item_total.getText().replaceAll("[^\\d.]", ""));
    }

    //Adding all the prices of items which is a double and returning the sum
    public Double sumOfItems(){
        List<Double> total = addToCart.itemPrices();
        return total.stream().reduce(0.0, Double::sum);
    }

    //Comparing the itemTotal() method and sumOfItems() to verify that they are equal (Question 7)
    public void verifySumAndItemTotal(){
        // Asserting to check if itemTotal and sumOfItems are equal
        if (Double.compare(itemTotal(), sumOfItems()) == 0) {
            System.out.println("The item total and the sum of items are equal.");
        } else {
            System.out.println("The item total and the sum of items are not equal.");
        }
    }

    public Double tax(){
        SelenideElement tax = $x("//div[@class=\"summary_tax_label\"]");
        return Double.parseDouble(tax.getText().replaceAll("[^\\d.]", ""));
    }

    //Summing the tax() and itemTotal()
    public Double sumOfTaxAndItemTotal(){
        return tax() + itemTotal();
    }

    public Double totalAmount(){
        SelenideElement total = $x("//div[@class=\"summary_total_label\"]");
        return Double.parseDouble(total.getText().replaceAll("[^\\d.]", ""));
    }

    //Comparing the sumOfTaxAndItemTotal() and totalAmount() to verify that they are equal (Question 8)
    public void verifyTotalAmountAndSum(){
        // Asserting to check if itemTotal and sumOfItems are equal
        if (Double.compare(sumOfTaxAndItemTotal(), totalAmount()) == 0) {
            System.out.println("The sum of the tax and item total and the total amount are equal.");
        } else {
            System.out.println("The sum of the tax and item total and the total amount are not equal.");
        }
    }


    //Question 9
    public SelenideElement finishBtn(){
        return $("#finish");
    }

    public void clickFinishBtn(){
        finishBtn().click();
    }

    public void verifyOrderCompletion(){
        String completionUrl = WebDriverRunner.currentFrameUrl();

        if(completionUrl.equals("https://www.saucedemo.com/checkout-complete.html")){
            System.out.println("You have been directed to the complete order page successfully");
        } else{
            System.out.println("Could not ge directed to the complete order page");
        }

    }

    public void verifyBadgeNumberDisappears(){
        addToCart.shoppingBadgeNumber().shouldNot(exist);
    }


}
