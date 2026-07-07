package com.qa.java.listener;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.java.utility.Utility;

public class TestListener implements ITestListener{
	@Override
    public void onTestFailure(ITestResult result) {
		
		Utility.takeScreenShot(result.getName());
		System.out.println(result.getName()+"Test Failed");
		
	}
	
	@Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(result.getName() + " Test Passed");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(result.getName() + " Test Started");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(result.getName() + " Test Skipped");
    }

}
