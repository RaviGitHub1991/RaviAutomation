package com.qa.java.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

import com.qa.java.utility.WebEventListener;

public class TestBase {
	public static WebDriver driver;
	public static Properties prop;

	public TestBase() {

		try {
			FileInputStream fis = new FileInputStream(
					"C:/Users/Admin/eclipse-workspace/MavenDemoTest/src/main/java/com//qa/java/config/config.properties");
			prop = new Properties();
			prop.load(fis);
		} catch (IOException e) {
		}

	}

	public static void initialization() {
		ChromeOptions options = new ChromeOptions();
		FirefoxOptions fireFoxOptions = new FirefoxOptions();
		EdgeOptions edgeOptions = new EdgeOptions();
//		options.addArguments("--headless=new");
//		options.addArguments("--disable-notifications");
//		fireFoxOptions.addArguments("--headless");
//		edgeOptions.addArguments("--headless=new");
		String browser = prop.getProperty("browserName");
		if (browser.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver(options);
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver(fireFoxOptions);
		} else {
			driver = new EdgeDriver(edgeOptions);
		}

		WebEventListener listener = new WebEventListener();

		driver = new EventFiringDecorator<>(listener).decorate(driver);

		driver.get(prop.getProperty("url"));


		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}


}
