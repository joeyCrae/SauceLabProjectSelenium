package com.saucedemo.Pages;

import com.codeborne.selenide.ElementsCollection;

import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$$x;

public class addToCart {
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

}
