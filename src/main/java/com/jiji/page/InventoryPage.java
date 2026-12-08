package com.jiji.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.jiji.base.BasePage;

public class InventoryPage extends BasePage{
	public InventoryPage(WebDriver driver, WebDriverWait wait) {
		super(driver, wait);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	
	public void addProductToCart(String productName) {
		String productId="add-to-cart-"+productName.toLowerCase().replace(" ","-");
	WebElement product=driver.findElement(By.id(productId));
	scrollToView(product);
	product.click();
	}

	@FindBy(id="shopping_cart_container")
	private WebElement cart;
	
	
	public void clickCart() {
		scrollToView(cart);
		cart.click();
	}
}
