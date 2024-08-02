package com.saucedemo.Pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AddToCart {

    public static AddToCart addTocart() {
        return new AddToCart();
    }

    List<Double> prices = new ArrayList<>();

    public ElementsCollection addToCartBtns() {
        return $$x("//button[text()=\"Add to cart\"]");
    }


    //Asserting that button changes to remove

    public SelenideElement shoppingBadgeNumber() {
        return $x("//span[@class=\"shopping_cart_badge\"]");
    }

    //Verify Badge Number Increment
    public void verifyBadgeNumber(int badgeNumber) {
        for (int i = 0; i < badgeNumber; i++) {
            addToCartBtns().get(i).click();

            //Verify that the badge number count increments by 1
            shoppingBadgeNumber().shouldHave(Condition.exactText(String.valueOf(i + 1)));
        }

    }

    public SelenideElement cartBtn() {
        return $x("//a[@class=\"shopping_cart_link\"]");
    }

    public void clickCartBtn() {
        cartBtn().click();
    }

    public ElementsCollection prices() {
        return $$x("//div[@class=\"inventory_item_price\"]");
    }

    //Getting the prices of the items as a double
    public List<Double> itemPrices() {
        prices.clear();
        prices().forEach(price -> {
            Double priceAmount = Double.parseDouble(price.getText().replace("$", ""));
            prices.add(priceAmount);
        });
        return prices;
    }

    public ElementsCollection items() {
        return $$x("//div[@class=\"inventory_item_name\"]");
    }

    //Getting the names of the items
    public void itemNames() {
        items().forEach(SelenideElement::getText);
    }

    //Verify Cart items
    public void verifyCartItems() {
        // Find all cart items
        ElementsCollection cartItems = $$(".cart_item");

        // Iterate over each cart item and assert the visibility and correctness of item names and prices
        for (SelenideElement cartItem : cartItems) {
            String itemName = cartItem.$(".inventory_item_name").text();
            String itemPrice = cartItem.$(".inventory_item_price").text();

            switch (itemName) {
                case "Sauce Labs Backpack":
                    if (itemPrice.equals("$29.99")) {
                        cartItem.$(".inventory_item_name").shouldHave(text("Sauce Labs Backpack"));
                    } else {
                        throw new AssertionError("Unexpected price for Sauce Labs Backpack: " + itemPrice);
                    }
                    break;
                case "Sauce Labs Bolt T-Shirt":
                    if (itemPrice.equals("$15.99")) {
                        cartItem.$(".inventory_item_name").shouldHave(text("Sauce Labs Bolt T-Shirt"));
                    } else {
                        throw new AssertionError("Unexpected price for Sauce Labs Bolt T-Shirt: " + itemPrice);
                    }
                    break;
                case "Sauce Labs Onesie":
                    if (itemPrice.equals("$7.99")) {
                        cartItem.$(".inventory_item_name").shouldHave(text("Sauce Labs Onesie"));
                    } else {
                        throw new AssertionError("Unexpected price for Sauce Labs Onesie: " + itemPrice);
                    }
                    break;
                default:
                    throw new AssertionError("Unexpected item: " + itemName);
            }
        }
    }

    public ElementsCollection removeBtns(){
        return $$x("//button[text()=\"Remove\"]");
    }

    public void verifyBadgeNumberDecrement(int currentBadgeNumber){

        //Clicking the third remove button
        removeBtns().get(2).click();

        //Calculating the new badge number
        int newBadgeNumber = currentBadgeNumber - 1;

        //Verify that the badge number count increments by 1
        shoppingBadgeNumber().shouldHave(Condition.exactText(String.valueOf(newBadgeNumber)));

    }


}