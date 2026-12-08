package com.jiji.base;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;
	protected JavascriptExecutor js;
	
	public BasePage(WebDriver driver, WebDriverWait wait) {
		if(driver==null)throw new IllegalArgumentException("!Driver is null");
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	 public void scrollDown() {
	        js.executeScript("window.scrollBy(0, 500);");
	    }

	    public void scrollUp() {
	        js.executeScript("window.scrollBy(0, -500);");
	    }
	    
	 public WebElement scrollAndFind(By locator) {

	        for (int i = 0; i < 10; i++) {

	            try {
	                WebElement element = driver.findElement(locator);

	                if (element.isDisplayed()) {
	                    return element;
	                }

	            } catch (NoSuchElementException e) {
	                // Continue scrolling
	            }

	            scrollDown();
	        }

	        throw new NoSuchElementException("Element not found: " + locator);
	    }

	public void scrollToView(WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",element);
	}
	
	public void click(WebElement element) {
		element.click();
	}
	
	public void getText(WebElement element) {
		element.getText();
	}
	
	public void sendText(WebElement element,String value) {
		element.sendKeys(value);
	}

}
