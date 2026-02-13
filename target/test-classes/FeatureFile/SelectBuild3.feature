@smoke
Feature: Select Hotel functionality in Adactin application

  Scenario: Select a hotel and continue booking
    Given Select a hotel booking
    And User clicks on Continue button

  Scenario Outline: Successful hotel booking with valid details
    Given User enter details
    When User enters valid "<FirstName>" and "<LastName>" and "<BillAddress>"
    When User enters Credit Card Number
      | 1234567890123456 |
    When User selects Credit Card Type
    When User selects Expiry Month
    When User selects Expiry Year
    When User enters CVV Number
      | 1234 |
    And User clicks on Book Now button
    And Hotel booking should be successful
    And User click on my linerary
  # Single Dimensional List

    Examples:
      | FirstName | LastName      | BillAddress |
      | Yamuna    | Karunamoorthi | Chennai     |
