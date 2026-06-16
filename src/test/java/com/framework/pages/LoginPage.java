package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Arrays;
import java.util.List;

/**
 * Page object for the SauceDemo login page (https://www.saucedemo.com/).
 */
public class LoginPage {

    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = ".login_credentials")
    private WebElement credentialsBlock;

    @FindBy(css = ".login_password")
    private WebElement passwordBlock;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /**
     * @return each line shown in the "Accepted usernames are:" hint block,
     * including the header line itself.
     */
    public List<String> getSuggestedUsernames() {
        return Arrays.asList(credentialsBlock.getText().split("\\r?\\n"));
    }

    /**
     * @return the full text of the "Password for all users:" hint block.
     */
    public String getSuggestedPasswordText() {
        return passwordBlock.getText();
    }

    public void login(String username, String password) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
        passwordInput.clear();
        passwordInput.sendKeys(password);
        loginButton.click();
    }
}
