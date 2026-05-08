package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{
    private static final By USERNAME_LOCATOR = By.id("username");
    private static final By PASSWORD_LOCATOR = By.id("password");
    private static final By LOGIN_BUTTON_LOCATOR = By.id("submit");

    public LoginPage() {
        super();
    }

    private void enterUsername(String username) {
        type(USERNAME_LOCATOR, username);
    }

    private void enterPassword(String password) {
        type(PASSWORD_LOCATOR, password);
    }

    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON_LOCATOR)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void submit(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_LOCATOR));
        enterUsername("guocuijian");
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_LOCATOR));
        enterPassword(password);
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON_LOCATOR));
        click(LOGIN_BUTTON_LOCATOR);
        try {
            Thread.sleep(10000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
