package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(css = "[name = 'username']")
    WebElement userName;

    @FindBy(css = "[name = password]")
    WebElement passwordField;

    public LoginPage enterData(String email, String password) {
        type(userName,email);
        type(passwordField,password);
        return this;
    }
    @FindBy(css = "button[type='submit']")
    WebElement yallaButton;
    public LoginPage clickYallaButton() {
        click(yallaButton);
        return this;
    }
    @FindBy(xpath = "//h3")
    WebElement successMessage;

    public LoginPage successTextPresent(String message) {
        assert successMessage.getText().contains(message);
        return this;

    }
}
