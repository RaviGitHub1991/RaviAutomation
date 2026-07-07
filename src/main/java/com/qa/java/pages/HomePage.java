package com.qa.java.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.java.base.TestBase;

public class HomePage extends TestBase {
	
	@FindBy(tagName="//b")
	WebElement userNameLable;
	
	@FindBy(xpath="//a[contains(text(),' Products')]")
	WebElement productsLink;
	
	@FindBy(xpath="//a[normalize-space()='Cart']")
	WebElement cartLink;
	
	@FindBy(xpath="//a[contains(text(),' Contact us')]")
	WebElement contactUsLink;
	
	@FindBy(xpath="//a[contains(text(),' Test Cases')]")
	WebElement testCasesLink;
	
	@FindBy(xpath="//a[contains(text(),'API Testing')]")
	WebElement apiTestingLink;
	
	@FindBy(xpath="//a[contains(text(),' Video Tutorials')]")
	WebElement videoTutorialsLink;
	
	
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public String validateUserLable() {
		return userNameLable.getText();
	}
	
	public String validateHomePageTitle() {
		return driver.getTitle();
	}
	
	public ProductsPage clickOnProductsLink() {
		
		return new ProductsPage(driver);
	}
	
	public CartPage clickOnCartLink() {
		return new CartPage(driver);
	}
	
	public ContactUsPage clickOnContactUsPage() {
		
		contactUsLink.click();
		return new ContactUsPage(driver);
	}
	
	
	
	

}
