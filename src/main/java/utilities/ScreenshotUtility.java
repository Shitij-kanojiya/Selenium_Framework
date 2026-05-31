package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import factory.DriverFactory;

public class ScreenshotUtility {
	
	public static String captureScreenshot(String testName) {
		File source = ((TakesScreenshot) 
						DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
		
		String destination = System.getProperty("user.dir")+ "/screenshots/" + testName + ".png" ;
		
		try {
			FileUtils.copyFile(source, new File(destination));
		}
		
		catch(IOException e) {
			e.printStackTrace();
		}
		
		return destination;
	}

}
