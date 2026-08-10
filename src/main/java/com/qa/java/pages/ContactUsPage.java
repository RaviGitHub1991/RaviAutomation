package com.qa.java.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.java.base.TestBase;

public class ContactUsPage extends TestBase {

	@FindBy(xpath = "//h2[contains(text(),'Contact ')]")
	WebElement contactLable;

	@FindBy(name = "name")
	WebElement contactNameField;

	@FindBy(name = "email")
	WebElement contactEmailField;

	@FindBy(name = "subject")
	WebElement contactSubField;

	@FindBy(id = "message")
	WebElement contactMsgField;

	@FindBy(name = "upload_file")
	WebElement contactUploadFile;

	@FindBy(xpath = "//input[@name='submit']")
	WebElement contactSubmitBtn;

	public ContactUsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String validateContactLable() {
		return contactLable.getText();
	}

	public void fillTheContactForm(String name, String email, String subject, String msg, String file) {

		contactNameField.sendKeys(name);
		contactEmailField.sendKeys(email);
		contactSubField.sendKeys(subject);
		contactMsgField.sendKeys(msg);
		contactUploadFile.sendKeys(file);
		contactSubmitBtn.click();
	}


}
