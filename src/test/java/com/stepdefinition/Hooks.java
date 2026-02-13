package com.stepdefinition;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.baseclass.BaseClass;

import cucumber.api.Scenario;

public class Hooks extends BaseClass {
	@Before
	public void preCondition() {
		openChromeBrowser();
		launchUrl("https://adactinhotelapp.com/");

	}

	@After
	public void postPre(Scenario s) {
		if (s.isFailed()) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			byte[] snap = ts.getScreenshotAs(OutputType.BYTES);
			s.embed(snap, "image/png");

		}
	}

	@After
	public void postConditions() {
		driver.close();
	}

}
