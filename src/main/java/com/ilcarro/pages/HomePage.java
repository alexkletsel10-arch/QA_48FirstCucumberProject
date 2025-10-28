package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h1")
    WebElement title;
    public HomePage isHomePageTitleDisplayed() {
        assert isElementDisplayed(title);

        return this;
    }
    @FindBy(css = "[href='/login']")
    WebElement loginLink;

    public LoginPage clickOnLoginLink() {
        click(loginLink);

        return new LoginPage(driver);
    }

    @FindBy(xpath = "//a[text()='Let car work']")
    WebElement letCarWork;
    public LetTheCarWorkPage selectLetTheCarWorkLink() {
        click(letCarWork);
        return new LetTheCarWorkPage(driver);

    }
}
