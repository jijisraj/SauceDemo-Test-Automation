package com.jiji.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.jiji.base.BasePage;
import com.jiji.utils.WaitUtils;

public class CartPage extends BasePage{
	
	private WebDriver driver;
    private WebDriverWait wait;
	public CartPage(WebDriver driver,WebDriverWait wait) {
		super(driver, wait);
		this.driver = driver;
		this.wait=wait;
		PageFactory.initElements(driver,this);
	}
	
	public void remove(String productName) {
		String productId="remove-"+productName.toLowerCase().replace(" ","-");
	WebElement product=driver.findElement(By.id(productId));
	scrollToView(product);
	product.click();
	}
	
	@FindBy(id="checkout")
	private WebElement checkout;
	
	public void clickCheckout() {
		scrollToView(checkout);
	WaitUtils.waitForElementClickable(driver,checkout).click();
		
	}
	
}
