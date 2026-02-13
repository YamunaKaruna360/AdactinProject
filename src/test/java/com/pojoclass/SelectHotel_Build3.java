package com.pojoclass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.BaseClass;

public class SelectHotel_Build3 extends BaseClass {
	
	public SelectHotel_Build3() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="radiobutton_0")
	private WebElement select;
	
	@FindBy(id="continue")
	private WebElement Continue;

	public WebElement getSelect() {
		return select;
	}

	public WebElement getContinue() {
		return Continue;
	}
}
