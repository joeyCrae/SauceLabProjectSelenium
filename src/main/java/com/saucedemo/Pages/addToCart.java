package com.saucedemo.Pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class addToCart {

    String amount;

    public static addToCart addTocart() {
        return new addToCart();
    }

    public ElementsCollection addToCartBtns(){
        ElementsCollection cartButtons = $$x("//button[text()=\"Add to cart\"]");

        //returning the first three add to cart buttons
        return cartButtons.first(3);
    }


    public void clickAddToCartBtns(){
        addToCartBtns().forEach(button -> button.click());
    }

    //Asserting that button changes to remove

    public SelenideElement cartBtn(){
        return $x("//a[@class=\"shopping_cart_link\"]");
    }

    public void clickCartBtn(){
        cartBtn().click();
    }

    public ElementsCollection prices(){
        return $$x("//div[@class=\"inventory_item_price\"]");
    }

    public void logAllPrices(){
        prices().forEach(price -> {
            Double priceAmount = Double.parseDouble(price.getText().replace("$", ""));
            System.out.println(priceAmount);
        });
    }



}
