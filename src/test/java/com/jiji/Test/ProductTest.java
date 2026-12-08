package com.jiji.Test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.jiji.base.BaseTest;
import com.jiji.listener.TestListener;
import com.jiji.page.InventoryPage;
import com.jiji.page.LoginPage;

@Listeners(TestListener.class)
public class ProductTest extends BaseTest{
	
	@Test
	public void productTest() {
	LoginPage login=new LoginPage(driver,wait);
	login.login();
	InventoryPage inventory=new InventoryPage(driver,wait);
	inventory.addProductToCart("Sauce Labs Backpack");
	inventory.addProductToCart("Sauce Labs Bike Light");
	inventory.addProductToCart("Sauce Labs Onesie");
	inventory.clickCart();
	Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
	}
	
}
