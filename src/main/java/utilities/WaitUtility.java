package utilities;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;

public class WaitUtility {
	
	public static void waitForElement(WebElement element){
		
		
		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(),
												Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.visibilityOf(element));
	}

}
