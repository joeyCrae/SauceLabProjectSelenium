package Tests;

import com.codeborne.selenide.Configuration;
import com.saucedemo.Pages.LoginPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginPageTest {


    @BeforeTest
    public void homePageTest(){
        Configuration.browser = "chrome";
        Configuration.headless = true;

        LoginPage login = LoginPage.loginPage();

        //Access the Popups Page
        login.goToLogin();

        //Type username and password
        login.typeUsername("standard_user");
        login.typePassword("secret_sauce");

        //Click login button
        login.clickLoginBtn();
    }
}
