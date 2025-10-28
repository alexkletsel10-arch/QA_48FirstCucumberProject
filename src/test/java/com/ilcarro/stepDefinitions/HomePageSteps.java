package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.ilcarro.pages.BasePage.driver;

public class HomePageSteps {

    @Given("User launches Chrome browser")
    public void launches_Chrome_browser(){
        new HomePage(driver).launchesBrowser();

    }
    @When("User open iLcarro HomePage")
    public void open_iLcarro_HomePage(){
        new HomePage(driver).openUrl();


    }
    @Then("User verifies HomePage title")
    public void verify_Home_Page_title(){
        new HomePage(driver).isHomePageTitleDisplayed();

    }
}
