package com.jiji.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.jiji.base.BasePage;

public class CheckoutPage extends BasePage{
    WebDriver driver;
    WebDriverWait wait;
	public CheckoutPage(WebDriver driver,WebDriverWait wait) {
		super(driver,wait);
		this.driver=driver;
		this.wait=wait;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(className="shopping_cart_container")
	private WebElement cart;
	
	
	@FindBy(id="first-name")
	private WebElement firstname;
	
	@FindBy(id="last-name")
	private WebElement lastname;
	
	@FindBy(id="postal-code")
	private WebElement postalcode;
	
	@FindBy(id="continue")
	private WebElement continu;

	public void enterFirstName(String value) {
		System.out.println("Current URL: " + driver.getCurrentUrl());

		System.out.println("Page title: " + driver.getTitle());

		System.out.println("First name count: " +
		    driver.findElements(By.id("first-name")).size());
		sendText(firstname,value);
	}
	
	public void lastname(String value) {
		sendText(lastname,value);
	}
	
	public void postalcode(String value) {
		sendText(postalcode,value);
	}
	
	public void clickContinue() {
		click(continu);
	}
}
