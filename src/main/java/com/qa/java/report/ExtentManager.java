package com.qa.java.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static ExtentReports extent;

	public static ExtentReports getInstance() {

		if (extent == null) {

			ExtentSparkReporter spark = new ExtentSparkReporter("./Reports/ExtentReport.html");

			spark.config().setDocumentTitle("Automation Report");
			spark.config().setReportName("Regression Suite");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			extent.setSystemInfo("Tester", "Ravi");
			extent.setSystemInfo("Browser", "Chrome");
			extent.setSystemInfo("Framework", "Selenium 4 + TestNG");
		}

		return extent;
	}

}
