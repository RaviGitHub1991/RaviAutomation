package com.qa.java.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.io.Files;
import com.qa.java.base.TestBase;

public class Utility extends TestBase {

	public static void waitForElementClickable(WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public static void takeScreenShot(String testName) {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/" + testName + ".png");
		try {
			Files.copy(src, dest);
			System.out.println("Screenshot captured successfully");
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public static Object[][] readDataFromExcel(String sheetName) {
		Object[][] data = null;
		File file = new File(
				"C:\\Users\\Admin\\eclipse-workspace\\MavenDemoTest\\src\\main\\java\\com\\qa\\java\\testdata\\testdata.xlsx");
		try {
			FileInputStream fis = new FileInputStream(file);
			Workbook wb = new XSSFWorkbook(fis);
			Sheet sheet = wb.getSheet(sheetName);
			int lastRowNum = sheet.getLastRowNum();
			int lastCellNum = sheet.getRow(0).getLastCellNum();

			data = new Object[lastRowNum][lastCellNum];
			DataFormatter farmatter = new DataFormatter();
			for (int i = 0; i < lastRowNum; i++) {
				for (int j = 0; j < lastCellNum; j++) {

					data[i][j] = farmatter.formatCellValue(sheet.getRow(i + 1).getCell(j));
				}
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return data;
	}
	
	public static Object[][] readContactFormFillData() throws IOException {

	    ObjectMapper mapper = new ObjectMapper();

	    JsonNode root = mapper.readTree(new File("C:\\Users\\Admin\\eclipse-workspace\\MavenDemoTest\\src\\test\\java\\resources\\testdata.json"));

	    JsonNode contactFormFill = root.get("contactFormFill");

	    Object[][] data = new Object[contactFormFill.size()][5];

	    for (int i = 0; i < contactFormFill.size(); i++) {

	        data[i][0] = contactFormFill.get(i).get("name").asText();
	        data[i][1] = contactFormFill.get(i).get("email").asText();
	        data[i][2] = contactFormFill.get(i).get("subject").asText();
	        data[i][3] = contactFormFill.get(i).get("msg").asText();
	        data[i][4] = contactFormFill.get(i).get("file").asText();
	    }

	    return data;
	}

}
