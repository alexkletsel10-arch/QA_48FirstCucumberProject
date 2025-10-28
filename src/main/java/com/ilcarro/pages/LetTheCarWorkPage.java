package com.ilcarro.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class LetTheCarWorkPage extends BasePage {

    public LetTheCarWorkPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "[placeholder = 'City']")
    WebElement city;

    @FindBy(css = "[name='manufacture']")
    WebElement make;

    @FindBy(css = "[name='model']")
    WebElement model;

    @FindBy(css = "[name='year']")
    WebElement year;

    @FindBy(css = "[name='doors']")
    WebElement doors;

    @FindBy(css = "[name='seats']")
    WebElement seats;

    @FindBy(css = "[name='carClass']")
    WebElement carClass;

    @FindBy(css = "[name='serialNumber']")
    WebElement serialNumber;

    @FindBy(css = "[name='pricePerDay']")
    WebElement pricePerDay;

    @FindBy(css = "[name='about']")
    WebElement about;

    @FindBy(css = "[name='image']")
    WebElement http;

    @FindBy(css = "[type='file']")
    WebElement file;


    public LetTheCarWorkPage enterCarData() {
        pause(1000);
        type(city, "Tel Aviv");
        type(make, "Audi");
        type(model, "Q8");
        type(year, "2025");
        type(doors, "4");
        type(seats, "5");
        type(carClass, "Premium");
        type(serialNumber, "123456767879");
        type(pricePerDay, "5000$");
        type(about, "Car is in decent condition");
        //type(http,"http://test.com/photo.jpg");
        attach(file, "/Users/alenkletsel/Dropbox/Screenshots/photo.jpg");

        return this;


    }

    @FindBy(xpath = "//button[text()='Submit']")
    WebElement submit;

    public LetTheCarWorkPage clickOnSubmitButton() {
        clickWithJs(submit,0,400);

        return this;

    }

    @FindBy(css = "[name='fuel']")
    WebElement fuelType;

    public LetTheCarWorkPage selectFuel(String fuel) {
        Select select = new Select(fuelType);
        select.selectByVisibleText(fuel);
        return this;
    }

    @FindBy(css = "[name = 'gear']")
    WebElement gearSelect;

    public LetTheCarWorkPage selectGear(String gear) {
        Select select = new Select(gearSelect);
        select.selectByVisibleText(gear);

        return this;
    }

    @FindBy(css = "[name = 'wheelsDrive']")
    WebElement wheelDrive;

    public LetTheCarWorkPage selectWD(String wd) {
        Select select = new Select(wheelDrive);
        select.selectByVisibleText(wd);
        return this;
    }

    @FindBy(css = ".error")
    WebElement errorMessage;

    public LetTheCarWorkPage isErrorMessageDisplayed(String message) {
        assert errorMessage.getText().contains(message);


        return this;
    }
}
