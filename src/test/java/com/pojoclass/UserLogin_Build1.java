package com.pojoclass;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.BaseClass;

public class UserLogin_Build1 extends BaseClass{
		
		public UserLogin_Build1() {
			PageFactory.initElements(driver, this);
			}
		@CacheLookup
	@FindBy(id="username")
    private WebElement txtName;
	
		@CacheLookup
	@FindBy(name="password")
	private WebElement txtPass;
	
		@CacheLookup
	@FindBy(name="login")
	private WebElement btnLogin;
		
    public WebElement getTxtName() {
		return txtName;
	}

	public WebElement getTxtPass() {
		return txtPass;
	}

	public WebElement getBtnLogin() {
		return btnLogin;
	}
	
}



