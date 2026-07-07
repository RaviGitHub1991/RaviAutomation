package com.qa.java.utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

import com.qa.java.base.TestBase;

public class WebEventListener extends TestBase implements WebDriverListener {
	
	@Override
    public void beforeClick(WebElement element) {
        System.out.println("Before clicking: " + element.getText());
    }

    @Override
    public void afterClick(WebElement element) {
        System.out.println("After clicking");
    }

    @Override
    public void beforeSendKeys(WebElement element, CharSequence... keysToSend) {
        System.out.println("Entering value: " + String.join("", keysToSend));
    }

    @Override
    public void afterSendKeys(WebElement element, CharSequence... keysToSend) {
        System.out.println("Value entered successfully");
    }

    @Override
    public void beforeGet(WebDriver driver, String url) {
        System.out.println("Navigating to: " + url);
    }

    @Override
    public void afterGet(WebDriver driver, String url) {
        System.out.println("Navigation completed");
    }

    @Override
    public void beforeFindElement(WebDriver driver, By locator) {
        System.out.println("Finding element: " + locator);
    }

    @Override
    public void afterFindElement(WebDriver driver, By locator, WebElement result) {
        System.out.println("Element found: " + locator);
    }

    @Override
    public void onError(Object target, java.lang.reflect.Method method,
                        Object[] args, java.lang.reflect.InvocationTargetException e) {
        System.out.println("Exception: " + e.getCause());
    }
	

}
