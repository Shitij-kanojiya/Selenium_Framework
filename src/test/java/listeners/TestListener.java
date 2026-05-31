package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import reports.ExtentManager;
import utilities.ScreenshotUtility;

public class TestListener implements ITestListener{
	
	ExtentReports extent = ExtentManager.getInstance();
	
	ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("Test Pass");
	}
	
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		String screenshotPath = ScreenshotUtility.captureScreenshot(result.getMethod().getMethodName());
		
		test.fail(result.getThrowable());
		
		try {
			test.addScreenCaptureFromPath(screenshotPath);
		}
		
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		test.skip("Test Skip");
	}
	
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	
	
}
