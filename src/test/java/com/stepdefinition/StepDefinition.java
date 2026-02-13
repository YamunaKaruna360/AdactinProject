package com.stepdefinition;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;
import com.pojoclass.BookHotel_Build4;
import com.pojoclass.BookingConfirmation_Build5;
import com.pojoclass.SearchHotel_Build2;
import com.pojoclass.SelectHotel_Build3;
import com.pojoclass.UserLogin_Build1;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;

public class StepDefinition extends BaseClass {
	@Given("User have to open the browser")
	public void user_have_to_open_the_browser() {
		openChromeBrowser();
	}

	@When("User have to enter the url for Adactin login page")
	public void user_have_to_enter_the_url_for_Adactin_login_page() {
		launchUrl("https://adactinhotelapp.com/");
	    
	}

	@When("User have to enter the valid username and password")
	public void user_have_to_enter_the_valid_username_and_password() throws IOException {
		 UserLogin_Build1 u =new  UserLogin_Build1();
		 u.getTxtName().sendKeys(dataDrivenFile("Sheet1",1,7));
		 u.getTxtPass().sendKeys(dataDrivenFile("Sheet1",1,8));
	}

	@When("User have to click the login button")
	public void user_have_to_click_the_login_button() {
		 UserLogin_Build1 u =new  UserLogin_Build1();
		 u.getBtnLogin().click();
	}

	@Given("Search hotel with valid details")
	public void search_hotel_with_valid_details() {
	   
	}

	@Given("User selects Sydney from Location dropdown")
	public void user_selects_Sydney_from_Location_dropdown() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement selLocation = s.getSelLocation();
		selectIndex(selLocation,5);
	}

	@When("User selects Hotel Creek from Hotels dropdown")
	public void user_selects_Hotel_Creek_from_Hotels_dropdown() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement selHotel = s.getSelHotel();
		selectVisiableText(selHotel,"Hotel Sunshine");
	}

	@When("User selects Standard from Room Type dropdown")
	public void user_selects_Standard_from_Room_Type_dropdown() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement selRoom = s.getSelRoom();
		selectVisiableText(selRoom,"Deluxe");
	}

	@When("User selects One from Number of Rooms")
	public void user_selects_One_from_Number_of_Rooms() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement selRoomNo = s.getSelRoomNo();
		selectIndex(selRoomNo,2);
	}
	@When("User enters Check In Date")
	public void user_enters_Check_In_Date() throws IOException {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement dateIn = s.getDateIn();
		String value = dataDrivenFile("Sheet1",5,0);
		dateIn.sendKeys(value);
	    
	}
    @When("User enters Check Out Date")
	public void user_enters_Check_Out_Date() throws IOException {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement dateOut = s.getDateOut();
		String value1= dataDrivenFile("Sheet1",1,1);
       	dateOut.sendKeys(value1);
	}

	@When("User selects One from Adults per Room")
	public void user_selects_One_from_Adults_per_Room() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
	 	WebElement selPer = s.getSelPer();
		selectIndex(selPer,3);
	}

	@When("User selects None from Children per Room")
	public void user_selects_None_from_Children_per_Room() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement selChil = s.getSelChil();
		selectIndex(selChil,1);
	}

	@When("User clicks on Search button")
	public void user_clicks_on_Search_button() {
		SearchHotel_Build2 s = new SearchHotel_Build2();
		WebElement search = s.getSearch();
	    search.click();
	}
	@Given("Select a hotel booking")
	public void select_a_hotel_booking() {
		SelectHotel_Build3 a = new SelectHotel_Build3();
		WebElement select = a.getSelect();
		select.click();
	}

	@Given("User clicks on Continue button")
	public void user_clicks_on_Continue_button() {
		SelectHotel_Build3 a = new SelectHotel_Build3();
	    WebElement continue1 = a.getContinue();
	    continue1.click();
	}
	@Given("User enter details")
	public void user_enter_details() {
		
	}
	@When("User enters valid {string} and {string} and {string}")
	public void user_enters_valid_and_and(String Name, String Lname, String Bill) throws InterruptedException {
		BookHotel_Build4 b1= new BookHotel_Build4();
		explicitWait(5);
		b1.getFirstName().sendKeys(Name);
		b1.getLastName().sendKeys(Lname);
	    b1.getBillNo().sendKeys(Bill);
	}

	@When("User enters Credit Card Number")
	public void user_enters_Credit_Card_Number(io.cucumber.datatable.DataTable da) {
		BookHotel_Build4 b1= new BookHotel_Build4();
		List<String> a = da.asList();
		b1.getCardNo().sendKeys(a.get(0));
	}

	@When("User selects Credit Card Type")
	public void user_selects_Credit_Card_Type() {
		BookHotel_Build4 b1= new BookHotel_Build4();
		 WebElement type = b1.getType();
		    selectIndex(type,4);
		
	}

	@When("User selects Expiry Month")
	public void user_selects_Expiry_Month() {
		BookHotel_Build4 b1= new BookHotel_Build4();
		 WebElement month = b1.getMonth();
		    selectVisiableText(month,"May");
	}

	@When("User selects Expiry Year")
	public void user_selects_Expiry_Year() {
		BookHotel_Build4 b1= new BookHotel_Build4();
		 WebElement year = b1.getYear();
		    selectContainsVisiableText(year,"2027");
	}

	@When("User enters CVV Number")
	public void user_enters_CVV_Number(io.cucumber.datatable.DataTable d) {
		BookHotel_Build4 b1= new BookHotel_Build4();
		List<String> as = d.asList();
		b1.getCvvNo().sendKeys(as.get(0));
	}

	@When("User clicks on Book Now button")
	public void user_clicks_on_Book_Now_button() {
		BookHotel_Build4 b1= new BookHotel_Build4();
		WebElement bookNow =b1.getBookNow();
	    bookNow.click();
	}
	@When("Hotel booking should be successful")
	public void hotel_booking_should_be_successful() {
		
	}
	@When("User click on my linerary")
	public void user_click_on_my_linerary() throws InterruptedException {
		
		 BookingConfirmation_Build5 b = new  BookingConfirmation_Build5();
		 WebElement itinerary =b.getItinerary();
		 Thread.sleep(5000);
		   itinerary.click();
		 }
}
