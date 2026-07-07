package com.qa.java.pages;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.java.base.TestBase;
import com.qa.java.utility.Utility;

public class LoginPage extends TestBase{
	
	@FindBy(name="email")
	WebElement userName;
	
	@FindBy(name="password")
	WebElement userPassword;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//img[contains(@alt,'Website')]")
	WebElement logoImg;
	
	@FindBy(xpath="//a[contains(text(),' Signup / Login')]")
	WebElement loginSignUpBtn;
	
	@FindBy(id="dismiss-button-element")
	WebElement clossWinPopUps;
	
	
	
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	
	public String validateLoginPageTitlt() {
		
		return driver.getTitle();
	}
	
	public boolean validateLoginPageLogo() {
		return logoImg.isDisplayed();
		
	}
	
	public HomePage login(String un,String pwd) {
		loginSignUpBtn.click();
		Utility.waitForElementClickable(loginBtn);
		userName.sendKeys(un);
		userPassword.sendKeys(pwd);
		loginBtn.click();
		
		return new HomePage(driver);
	}

}
