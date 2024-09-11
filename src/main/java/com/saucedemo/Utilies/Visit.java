package com.saucedemo.Utilies;

import com.codeborne.selenide.Configuration;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.saucedemo.BaseUrl.BaseUrl.BASE;

public class Visit {
    public void visitWindow(){
        open(BASE);
        webdriver().driver().getWebDriver().manage().window().maximize();
        Configuration.holdBrowserOpen = true;
    }
}
