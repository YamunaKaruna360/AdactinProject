package com.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JVMClass {
	public static void reportByJson(String jsonPath) {
		File f = new File("C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\AllReport\\JVMReport");
		Configuration c = new Configuration(f, "Adactin");

		List<String> li = new ArrayList<String>();
		li.add(jsonPath);

		ReportBuilder r = new ReportBuilder(li, c);
		r.generateReports();
	}

}
