package com.automation.steps;

import com.automation.driver.DriverManager;
import com.automation.pages.LoginPage;
import com.automation.pages.PreLoginPage;
import org.jbehave.core.annotations.*;
import org.openqa.selenium.WebDriver;

import static org.junit.Assert.*;


public class LoginSteps {

    private PreLoginPage preLoginPage;
    private LoginPage loginPage;
    private WebDriver driver;

    @BeforeScenario
    public void beforeStory() {
        driver = DriverManager.getDriver();
    }

    @Given("用户打开登录页面")
    public void givenUserOpensLoginPage() {
        preLoginPage = new PreLoginPage();
    }

    @When("用户输入用户名 $username 并点击next")
    public void whenUserEntersUsername(String username)  {
        preLoginPage.login(username);
    }

    @When("用户输入密码 $password,并提交")
    public void andUserEntersPassword(String password) {
        loginPage = new LoginPage();
        loginPage.submit(password);
    }

    @Then("用户应该成功进入登录界面")
    public void thenUserShouldLoginSuccessfully() {
        assertTrue("登录按钮应该可见", loginPage.isLoginPageDisplayed());
    }

    @Then("用户应该进入主页")
    public void thenUserShouldSeeErrorMessage() {
        String title = driver.getTitle();
        assertEquals("主页标题应该为 dashboard", "Dashboard", title);
    }

    @AfterScenario
    public void afterStory() {
        DriverManager.quitDriver();
    }
}