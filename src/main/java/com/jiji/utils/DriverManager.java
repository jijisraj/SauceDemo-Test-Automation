package com.jiji.utils;

import org.openqa.selenium.*;
public class DriverManager {
	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void setDriver(WebDriver driverRef) {
		driver.set(driverRef);
	}
	
	public static void quitDriver() {
		if(driver.get()!=null) {
			driver.get().quit();
		}
		driver.remove();
	}
}
