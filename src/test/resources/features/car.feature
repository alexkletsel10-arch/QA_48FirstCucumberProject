Feature: Let the car work
@CarForm

  Scenario: Fill in valid car info

    Given User launches Chrome browser
    When User open iLcarro HomePage
    And User clicks on Let the car work link
    And User enters car details and provides photo of the car
    And User clicks submit button
    Then Error message displayed
