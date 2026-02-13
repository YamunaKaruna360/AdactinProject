@sanity
Feature: To user navigates to Select Hotel page

  Scenario: Search hotel with valid details
    Given Search hotel with valid details
    And User selects Sydney from Location dropdown
    When User selects Hotel Creek from Hotels dropdown
    And User enters Check In Date
    And User enters Check Out Date
    And User selects Standard from Room Type dropdown
    And User selects One from Number of Rooms
    And User selects One from Adults per Room
    And User selects None from Children per Room
    Then User clicks on Search button
