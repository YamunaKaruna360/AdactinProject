package com.testrun;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.stepdefinition.JVMClass;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\src\\test\\resources\\FeatureFile", glue = "com.stepdefinition", dryRun = false, monochrome = true, plugin = {
		"html:C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\AllReport\\htmlReport",
		"junit:C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\AllReport\\junitReport\\adactin.xml",
		"json:C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\AllReport\\jsonReport\\ad.json" }, 
         tags = {"@smoke or @sanity" })

public class TestRunner extends JVMClass {
	@AfterClass
	public static void reports() {
		reportByJson("C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\AllReport\\jsonReport\\ad.json");
	}
}