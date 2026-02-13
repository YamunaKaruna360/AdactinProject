package com.pojoclass;

import java.net.CacheRequest;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.BaseClass;

public class SearchHotel_Build2 extends BaseClass {
	
	public SearchHotel_Build2() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="location")
	private WebElement selLocation;
	
	@FindBy(id="hotels")
	private WebElement selHotel;
	
	@FindBy(id="room_type")
	private WebElement selRoom;
	
	@FindBy(id="room_nos")
	private WebElement selRoomNo;
	
	@FindBy(xpath="//input[@id='datepick_in']")
	private WebElement dateIn;
	
	@FindBy(xpath="//input[@id='datepick_out']")
	private WebElement dateOut;
	
	@FindBy(id="adult_room")
	private WebElement selPer;
	
	@FindBy(id="child_room")
	private WebElement selChil;
	
	
	@FindBy(xpath="//input[@id='Submit']")
	private WebElement search;
	
	
	public WebElement getSelLocation() {
		return selLocation;
	}

	public WebElement getSelHotel() {
		return selHotel;
	}

	public WebElement getSelRoom() {
		return selRoom;
	}

	public WebElement getSelRoomNo() {
		return selRoomNo;
	}

	public WebElement getDateIn() {
		return dateIn;
	}

	public WebElement getDateOut() {
		return dateOut;
	}

	public WebElement getSelPer() {
		return selPer;
	}

	public WebElement getSelChil() {
		return selChil;
	}

	public WebElement getSearch() {
		return search;
	}
	
}
