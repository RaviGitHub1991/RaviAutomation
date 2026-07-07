package com.qa.java.test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.java.base.TestBase;
import com.qa.java.pages.ContactUsPage;
import com.qa.java.pages.HomePage;
import com.qa.java.pages.LoginPage;

public class HomePageTest extends TestBase{
	LoginPage loginPage;
	HomePage homePage;
	ContactUsPage contactUsPage;
	
	HomePageTest(){
		super();
	}
	
	@BeforeMethod
	public void setUp() {
		initialization();
		loginPage=new LoginPage(driver);
		homePage=new HomePage(driver);
		loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	
	@Test(priority=1)
	public void verifyHomePageTitleTest() {
		String actualTitle=homePage.validateHomePageTitle();
		Assert.assertEquals(actualTitle, "Automation Exercise","Home Page Title not matched");
	}
	
	@Test
	public void verifyClickContactUsPage() {
		contactUsPage=homePage.clickOnContactUsPage();
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
