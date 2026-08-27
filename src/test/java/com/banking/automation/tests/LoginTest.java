package com.banking.automation.tests;

import com.banking.automation.base.BaseTest;
import com.banking.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyBankingLoginPageTest() {

        LoginPage loginPage = new LoginPage(driver);

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(
                title.contains("ParaBank"),
                "Banking login page was not loaded successfully"
        );

        System.out.println("ParaBank Login Page loaded successfully");
    }

    @Test
    public void verifyValidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("john", "demo");

        Assert.assertTrue(
                driver.getPageSource().contains("Accounts Overview"),
                "Login was not successful"
        );

        System.out.println("Valid login successful");
    }
}