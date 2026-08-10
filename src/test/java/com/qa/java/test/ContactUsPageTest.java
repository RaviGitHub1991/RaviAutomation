package com.qa.java.test;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.qa.java.base.TestBase;
import com.qa.java.listener.TestListener;
import com.qa.java.pages.ContactUsPage;
import com.qa.java.pages.HomePage;
import com.qa.java.pages.LoginPage;
import com.qa.java.utility.Utility;

@Listeners(TestListener.class)
public class ContactUsPageTest extends TestBase {

	LoginPage loginPage;
	HomePage homePage;
	ContactUsPage contact;

	public ContactUsPageTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {
		initialization();
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);
		contact = new ContactUsPage(driver);
		loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
		homePage.clickOnContactUsPage();

	}

	@Test(priority = 1)
	public void verifyContactLable() {
		String actualText = contact.validateContactLable();
		Assert.assertEquals(actualText.trim(), "CONTACT US", "Contact lable not matching");
	}

//	@Test(dataProvider = "readData", priority = 2)
//	public void verifyDataFill(String name, String email, String sub, String msg, String file) {
//		contact.fillTheContactForm(name, email, sub, msg, file);
//
//	}

//	@DataProvider(name = "readData")
//	public Object[][] readData() {
//
//		return Utility.readDataFromExcel("inputData");
//	}
	
	@DataProvider(name="ContactFormFillData")
	public Object[][] getContactFormFillData() throws IOException{
		return Utility.readContactFormFillData();
		
	}
	
	@Test(dataProvider = "ContactFormFillData")
	public void contactFormFillTest(String name, String email, String sub, String msg, String file) {
		contact.fillTheContactForm(name, email, sub, msg, file);
		
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
