package com.qa.java.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"src/test/java/resources/features"},
		glue= {"om.qa.java.stepdefinitions"},
		plugin = {
				"pretty",
		        "html:target/cucumber-report.html"		
		}
		)

public class TestRunner extends AbstractTestNGCucumberTests{

}
