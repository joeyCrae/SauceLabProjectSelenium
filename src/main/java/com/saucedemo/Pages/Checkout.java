package com.saucedemo.Pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.saucedemo.Utilies.randomNameGenerator;
import com.saucedemo.Utilies.randomZipCodeGenerator;


import static com.codeborne.selenide.Condition.*    ;
import static com.codeborne.selenide.Selenide.*;

public class Checkout {

    String first_name = randomNameGenerator.generateRandomFirstName();;
    String last_name = randomNameGenerator.generateRandomLastName();

    String zipCode = randomZipCodeGenerator.generateZipCodes();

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

    public SelenideElement continueBtn(){
        return $("#continue");
    }

    public void clickContinueBtn(){
        continueBtn().click();
    }


    //Verify that the user cannot proceed if all fields are not filled (Question 6)
    public void verifyUserCannotProceed(){
        ElementsCollection fields = $$(".form_group");
        fields.forEach(field -> field.shouldBe(empty));

        SelenideElement errorField = $(".error-message-container");

        SelenideElement errorMessage = $x("//h3[@data-test=\"error\"]");
        String expectedErrorText = errorMessage.getText();

        //Verifying the error field displays
        errorField.shouldBe(visible);

        //Verifying that the error field contains the error message
        errorField.shouldHave(Condition.text(expectedErrorText));
    }

    public SelenideElement errorBtn(){
        return $(".error-button");
    }

    public void closeErrorMessage(){
        errorBtn().click();
    }


    //Filling the form with random data (Question 5)
    public void typeFirstName(){
        firstNameField().setValue(first_name);
    }

    public SelenideElement lastNameField(){return $("#last-name");}

    public void typeLastName(){
        lastNameField().setValue(last_name);
    }

    public SelenideElement zipCodeField(){
        return $("#postal-code");
    }

    public void typeZipCode(){
        zipCodeField().setValue(zipCode);
    }

}
