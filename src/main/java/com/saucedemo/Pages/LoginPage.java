package com.saucedemo.Pages;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.saucedemo.Utilies.Visit;

import static com.codeborne.selenide.Selenide.*;

import static com.saucedemo.BaseUrl.BaseUrl.BASE;

public class LoginPage {

    Visit visit = new Visit();
    public static LoginPage loginPage() {
        return new LoginPage();
    }

    public void goToLogin() {
        visit.visitWindow();
    }

    public SelenideElement username(){
        return $("#user-name");
    }

    public SelenideElement password(){
        return $("#password");
    }

    public SelenideElement loginBtn(){
        return $("#login-button");
    }

    public void typeUsername(String name){
        username().setValue(name);
    }

    public void typePassword(String password){
        password().setValue(password);
    }

    public void clickLoginBtn(){
        loginBtn().click();
    }

}
