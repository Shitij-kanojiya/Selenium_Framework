package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.*;

import utilities.ConfigReader;

import factory.DriverFactory;
public class BaseTest {
	
	protected WebDriver driver;
	
	@BeforeMethod
	
	public void setup() {
		WebDriverManager.chromedriver().setup();
		
		driver = new ChromeDriver();
		
		DriverFactory.setDriver(driver);
		
		driver.manage().window().maximize();
		
		driver.manage()
			.timeouts()
			.implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(ConfigReader.getUrl());
	}
	
	@AfterMethod
	public void tearDown() {
		DriverFactory.getDriver().quit();
		DriverFactory.unload();
	}

}
