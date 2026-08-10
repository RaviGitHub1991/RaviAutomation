package com.qa.java.test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.qa.java.base.TestBase;
import com.qa.java.listener.TestListener;
import com.qa.java.pages.HomePage;
import com.qa.java.pages.LoginPage;

@Listeners(TestListener.class)
public class LoginPageTest extends TestBase {
	LoginPage loginPage;
	HomePage homePage;

	public LoginPageTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {
		initialization();
		loginPage = new LoginPage(driver);
		// homePage=new HomePage(driver);
	}

	@Test(priority = 2,retryAnalyzer = RetryAnalyzer.class)
	public void loginPageTitle() {
		String validateLoginPageTitlt = loginPage.validateLoginPageTitlt();
		Assert.assertEquals(validateLoginPageTitlt, "Automation Exerciseeee");
	}

	@Test(priority = 1)
	public void loginPageLogoTest() {
		boolean flag = loginPage.validateLoginPageLogo();
		Assert.assertTrue(flag);
	}

	@Test(priority = 3)
	public void loginTest() {
		homePage = loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();

	}
	

}
