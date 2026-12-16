package org.gmailautomation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.edge.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

//Base class---added by tester2
//updated by Tester2
public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	@Parameters({ "browser", "url" })
	public void setUp(String browser, String url) {

		switch (browser.toLowerCase()) {

		case "chrome":
			driver = new ChromeDriver();
			break;

		case "firefox":
			System.setProperty("webdriver.gecko.driver",
			        System.getProperty("user.dir")
			        + "/drivers/geckodriver.exe");

			driver = new FirefoxDriver();			
			break;
		case "edge":
			driver = new EdgeDriver();
			break;

		default:
			throw new IllegalArgumentException("Invalid browser: " + browser);
		}

		driver.manage().window().maximize();
		driver.get(url);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {

		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}

}
