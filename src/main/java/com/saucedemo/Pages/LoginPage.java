package com.saucedemo.Pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

import static com.saucedemo.BaseUrl.BaseUrl.BASE;

public class LoginPage {

    public static LoginPage loginPage() {
        return new LoginPage();
    }

    public void goToLogin() {
        open(BASE);
        webdriver().driver().getWebDriver().manage().window().maximize();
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
