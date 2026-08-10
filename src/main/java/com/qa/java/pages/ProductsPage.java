package com.qa.java.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.qa.java.base.TestBase;

public class ProductsPage extends TestBase {

	public ProductsPage(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);
	}

}
