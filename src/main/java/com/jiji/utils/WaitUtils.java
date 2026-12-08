package com.jiji.utils;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	private static final int DEFAULT_TIMEOUT=10;

	public WaitUtils() {
		
	}
	
	//Explicit wait
		public static WebElement waitForElementVisible(WebDriver driver,WebElement element) {
			return new WebDriverWait(driver,Duration.ofSeconds(DEFAULT_TIMEOUT))
					.until(ExpectedConditions.visibilityOf(element));
		}
		
		public static WebElement waitForElementClickable(WebDriver driver,WebElement element) {
			return new WebDriverWait(driver,Duration.ofSeconds(DEFAULT_TIMEOUT))
					.until(ExpectedConditions.elementToBeClickable(element));
		}
		
		public static WebElement waitForElementPresence(WebDriver driver,By locator) {
			return new WebDriverWait(driver,Duration.ofSeconds(DEFAULT_TIMEOUT))
					.until(ExpectedConditions.presenceOfElementLocated(locator));
			
		}
		
		//Fluent Wait
		public static WebElement fluentWaitForElement(WebDriver driver,By locator) {
			FluentWait<WebDriver> wait=new FluentWait<>(driver)
					.withTimeout(Duration.ofSeconds(15))
					.pollingEvery(Duration.ofMillis(500))
					.ignoring(NoSuchElementException.class)
					.ignoring(StaleElementReferenceException.class);
			return wait.until(d->d.findElement(locator));
		}
		
		
}
