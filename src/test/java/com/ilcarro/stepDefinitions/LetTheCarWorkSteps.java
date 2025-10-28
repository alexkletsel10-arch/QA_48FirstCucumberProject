package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LetTheCarWorkPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.ilcarro.pages.BasePage.driver;

public class LetTheCarWorkSteps {

    @And("User clicks on Let the car work link")
    public void clickOnLetTheCarWorkLink(){
        new HomePage(driver).selectLetTheCarWorkLink();

    }
    @And("User enters car details and provides photo of the car")
    public void enterCarDetails(){
        new LetTheCarWorkPage(driver).enterCarData()
                .selectFuel("Petrol")
                .selectGear("Automatic")
                .selectWD("RWD");


    }
    @And("User clicks submit button")
    public void  clickSubmitButton(){
        new LetTheCarWorkPage(driver).clickOnSubmitButton();

    }
    @Then("Error message displayed")
    public void errorMessageDisplayed(){
       new LetTheCarWorkPage(driver).isErrorMessageDisplayed("Failed to submit car");

    }

}
