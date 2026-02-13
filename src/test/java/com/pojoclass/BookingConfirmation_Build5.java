package com.pojoclass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.BaseClass;

public class BookingConfirmation_Build5 extends BaseClass {
	
	public BookingConfirmation_Build5() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='my_itinerary']")
	private WebElement itinerary;

	public WebElement getItinerary() {
		return itinerary;
	}
}
