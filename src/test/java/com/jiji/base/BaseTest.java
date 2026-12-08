package com.jiji.base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.jiji.utils.DriverManager;
import com.jiji.utils.PropertyUtils;

public class BaseTest { 
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	@BeforeMethod
	public void setup()  {
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();

		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile.password_manager_leak_detection", false);
		prefs.put("autofill.profile_enabled", false);
		options.setExperimentalOption("prefs", prefs);

		options.addArguments("--disable-features=PasswordLeakDetection");
		options.addArguments("--disable-save-password-bubble");
		options.addArguments("--incognito");
		WebDriver webDriver=new ChromeDriver();
		DriverManager.setDriver(webDriver);
		driver=DriverManager.getDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get(PropertyUtils.get("baseUrl"));
		}
	
	
	@AfterMethod
	public void teardown() {
		if(driver!=null) {
			driver.quit();
		} 
	}  
}
