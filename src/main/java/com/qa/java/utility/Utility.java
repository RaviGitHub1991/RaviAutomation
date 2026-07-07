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

import com.google.common.io.Files;
import com.qa.java.base.TestBase;

public class Utility extends TestBase{
	
	public static void waitForElementClickable(WebElement locator) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public static void takeScreenShot(String testName) {
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./screenshot/"+testName+".png");
		try {
			Files.copy(src, dest);
			System.out.println("Screenshot captured successfully");
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	public static Object[][] readDataFromExcel(String sheetName) {
		Object[][] data=null;
		File file=new File("C:\\Users\\Admin\\eclipse-workspace\\MavenDemoTest\\src\\main\\java\\com\\qa\\java\\testdata\\testdata.xlsx");
		try {
			FileInputStream fis=new FileInputStream(file);
			Workbook wb=new XSSFWorkbook(fis);
			Sheet sheet = wb.getSheet(sheetName);
			int lastRowNum = sheet.getLastRowNum();
			int lastCellNum = sheet.getRow(0).getLastCellNum();
			
			data=new Object[lastRowNum][lastCellNum];
			DataFormatter farmatter=new DataFormatter();
			for(int i=0;i<lastRowNum;i++) {
				for(int j=0;j<lastCellNum;j++) {
					
					data[i][j]=farmatter.formatCellValue(sheet.getRow(i+1).getCell(j));
				}
			}
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return data;
	}

}
