package com.jiji.listener;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;


	import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.jiji.utils.DriverManager;
import com.jiji.utils.ExtentManager;
import com.jiji.utils.ScreenShotUtils;

	public class TestListener implements ITestListener {

		 private static ExtentReports extent = ExtentManager.getInstance();

		    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	    @Override
	    public void onTestStart(ITestResult result) {
	    	ExtentTest extentTest =
	                extent.createTest(result.getMethod().getMethodName());

	        test.set(extentTest);

	        System.out.println("Test Started: " + result.getName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	    	 test.get().pass("Test Passed");
	        System.out.println("Test Passed: " + result.getName());
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	    	 test.get().fail(result.getThrowable());
	        System.out.println("Test Failed: " + result.getName());
	        WebDriver driver = DriverManager.getDriver();

	        if (driver != null) {

	            String screenshotPath =
	                    ScreenShotUtils.captureScreenshot(
	                            driver, result.getName());

	            if (screenshotPath != null) {

	                try {
	                    test.get().addScreenCaptureFromPath(
	                            screenshotPath);

	                } catch (Exception e) {
	                    e.printStackTrace();
	                }
	            }

	        } else {
	            System.out.println("Driver is null!");
	        }
	    
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	    	 test.get().skip("Test Skipped");
	        System.out.println("Test Skipped: " + result.getName());
	    }
	    
	    @Override
	    public void onFinish(ITestContext context) {

	        System.out.println("onFinish() called");

	        extent.flush();

	        System.out.println("Extent Report Flushed Successfully!");
	    }
	}
	

