package com.automation.tests;

import com.automation.driver.DriverManager;
import com.automation.pages.LoginPage;
import com.automation.pages.PreLoginPage;
import org.junit.After;
import org.junit.Test;

public class LoginTest {

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Test
    public void testLogin() throws InterruptedException {
        PreLoginPage preLoginPage = new PreLoginPage();
        String username = "guocuijian";
        String password = "Admin_1234";
        preLoginPage.login(username);

        LoginPage loginPage = new LoginPage();
        loginPage.submit(password);


        Thread.sleep(10*1000);
    }
}