package com.automation.pages;

import com.automation.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PreLoginPage extends BasePage{

    private static final By USERNAME_LOCATOR = By.id("username");
    private static final By NEXT_BUTTON_LOCATOR = By.id("next");

    public PreLoginPage() {
        super();
        openUrl(Config.BASE_URL);
    }

    public void enterUsername(String username) {
        type(USERNAME_LOCATOR, username);
    }

    public void clickNextButton() {
        click(NEXT_BUTTON_LOCATOR);
    }

    public void login(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_LOCATOR));
        enterUsername(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(NEXT_BUTTON_LOCATOR));
        clickNextButton();
    }
}
