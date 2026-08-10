package com.qa.java.stepdefinitions;

import com.qa.java.base.TestBase;

import io.cucumber.java.en.Given;

public class LoginSteps extends TestBase{
	@Given("I am on the login page")
    public void launchApp() {
        driver.get("https://automationexercise.com/");
    }

    @Given("I enter the valid credentials")
    public void enterCredentials() {

    }

    @Given("I check the login button")
    public void clickLogin() {

    }

    @Given("I should be redirected to dashboard")
    public void verifyHomePage() {
    	
    }


}
