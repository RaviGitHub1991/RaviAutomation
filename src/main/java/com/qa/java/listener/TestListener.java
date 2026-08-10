package com.qa.java.listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.qa.java.report.ExtentManager;
import com.qa.java.utility.Utility;

public class TestListener implements ITestListener {

	ExtentReports extent = ExtentManager.getInstance();
	ExtentTest test;

	@Override
	public void onTestFailure(ITestResult result) {

		Utility.takeScreenShot(result.getName());
		System.out.println(result.getName() + "Test Failed");
		//result.getTestName().
		//test.fail(result.getTestName());
		test.fail(result.getThrowable());

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getName() + " Test Passed");
		test.pass(result.getTestName());
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		System.out.println(result.getName() + " Test Started");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getName() + " Test Skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();

	}

}
