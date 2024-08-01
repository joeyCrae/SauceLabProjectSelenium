package com.saucedemo.Pages;

import com.codeborne.selenide.SelenideElement;
import com.saucedemo.Utilies.randomNameGenerator;

import static com.codeborne.selenide.Selenide.*;

public class Checkout {

    String firstname = randomNameGenerator.generateRandomFirstName();;
    String lastname = randomNameGenerator.generateRandomLastName();

    public static Checkout checkout() {
        return new Checkout();
    }

    public SelenideElement checkoutBtn(){
        return $("#checkout");
    }

    public void clickCheckoutBtn(){
        checkoutBtn().click();
    }

    public SelenideElement firstNameField(){
        return $("#first-name");
    }

    public void typeFirstName(){
        firstNameField().setValue(firstname);
    }

    public SelenideElement lastNameField(){return $("#last-name");}

    public void typeLastName(){
        lastNameField().setValue(lastname);
    }

}
