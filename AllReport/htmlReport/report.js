$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("C:/Users/Yamuna K/eclipse-workspace/Adactin_Cucumber/src/test/resources/FeatureFile/Adactin.feature");
formatter.feature({
  "name": "To verify the functionalities of the Adactin login Page",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@smoke"
    }
  ]
});
formatter.scenario({
  "name": "To check the vaild crendentials in logi Page",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@smoke"
    }
  ]
});
formatter.step({
  "name": "User have to open the browser",
  "keyword": "Given "
});
formatter.match({
  "location": "StepDefinition.user_have_to_open_the_browser()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User have to enter the url for Adactin login page",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_have_to_enter_the_url_for_Adactin_login_page()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User have to enter the valid username and password",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_have_to_enter_the_valid_username_and_password()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User have to click the login button",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_have_to_click_the_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.uri("C:/Users/Yamuna K/eclipse-workspace/Adactin_Cucumber/src/test/resources/FeatureFile/SearchBuild2.feature");
formatter.feature({
  "name": "To user navigates to Select Hotel page",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@sanity"
    }
  ]
});
formatter.scenario({
  "name": "Search hotel with valid details",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@sanity"
    }
  ]
});
formatter.step({
  "name": "Search hotel with valid details",
  "keyword": "Given "
});
formatter.match({
  "location": "StepDefinition.search_hotel_with_valid_details()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects Sydney from Location dropdown",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_selects_Sydney_from_Location_dropdown()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects Hotel Creek from Hotels dropdown",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_selects_Hotel_Creek_from_Hotels_dropdown()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enters Check In Date",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_enters_Check_In_Date()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enters Check Out Date",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_enters_Check_Out_Date()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects Standard from Room Type dropdown",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_selects_Standard_from_Room_Type_dropdown()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects One from Number of Rooms",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_selects_One_from_Number_of_Rooms()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects One from Adults per Room",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_selects_One_from_Adults_per_Room()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects None from Children per Room",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_selects_None_from_Children_per_Room()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on Search button",
  "keyword": "Then "
});
formatter.match({
  "location": "StepDefinition.user_clicks_on_Search_button()"
});
formatter.result({
  "status": "passed"
});
formatter.uri("C:/Users/Yamuna K/eclipse-workspace/Adactin_Cucumber/src/test/resources/FeatureFile/SelectBuild3.feature");
formatter.feature({
  "name": "Select Hotel functionality in Adactin application",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@smoke"
    }
  ]
});
formatter.scenario({
  "name": "Select a hotel and continue booking",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@smoke"
    }
  ]
});
formatter.step({
  "name": "Select a hotel booking",
  "keyword": "Given "
});
formatter.match({
  "location": "StepDefinition.select_a_hotel_booking()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on Continue button",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_clicks_on_Continue_button()"
});
formatter.result({
  "status": "passed"
});
formatter.scenarioOutline({
  "name": "Successful hotel booking with valid details",
  "description": "",
  "keyword": "Scenario Outline"
});
formatter.step({
  "name": "User enter details",
  "keyword": "Given "
});
formatter.step({
  "name": "User enters valid \"\u003cFirstName\u003e\" and \"\u003cLastName\u003e\" and \"\u003cBillAddress\u003e\"",
  "keyword": "When "
});
formatter.step({
  "name": "User enters Credit Card Number",
  "keyword": "When ",
  "rows": [
    {
      "cells": [
        "1234567890123456"
      ]
    }
  ]
});
formatter.step({
  "name": "User selects Credit Card Type",
  "keyword": "When "
});
formatter.step({
  "name": "User selects Expiry Month",
  "keyword": "When "
});
formatter.step({
  "name": "User selects Expiry Year",
  "keyword": "When "
});
formatter.step({
  "name": "User enters CVV Number",
  "keyword": "When ",
  "rows": [
    {
      "cells": [
        "1234"
      ]
    }
  ]
});
formatter.step({
  "name": "User clicks on Book Now button",
  "keyword": "And "
});
formatter.step({
  "name": "Hotel booking should be successful",
  "keyword": "And "
});
formatter.step({
  "name": "User click on my linerary",
  "keyword": "And "
});
formatter.examples({
  "name": "",
  "description": "",
  "keyword": "Examples",
  "rows": [
    {
      "cells": [
        "FirstName",
        "LastName",
        "BillAddress"
      ]
    },
    {
      "cells": [
        "Yamuna",
        "Karunamoorthi",
        "Chennai"
      ]
    }
  ]
});
formatter.scenario({
  "name": "Successful hotel booking with valid details",
  "description": "",
  "keyword": "Scenario Outline",
  "tags": [
    {
      "name": "@smoke"
    }
  ]
});
formatter.step({
  "name": "User enter details",
  "keyword": "Given "
});
formatter.match({
  "location": "StepDefinition.user_enter_details()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enters valid \"Yamuna\" and \"Karunamoorthi\" and \"Chennai\"",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_enters_valid_and_and(String,String,String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enters Credit Card Number",
  "rows": [
    {
      "cells": [
        "1234567890123456"
      ]
    }
  ],
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_enters_Credit_Card_Number(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects Credit Card Type",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_selects_Credit_Card_Type()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects Expiry Month",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_selects_Expiry_Month()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User selects Expiry Year",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_selects_Expiry_Year()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enters CVV Number",
  "rows": [
    {
      "cells": [
        "1234"
      ]
    }
  ],
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_enters_CVV_Number(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User clicks on Book Now button",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_clicks_on_Book_Now_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Hotel booking should be successful",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.hotel_booking_should_be_successful()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User click on my linerary",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinition.user_click_on_my_linerary()"
});
formatter.result({
  "status": "passed"
});
});