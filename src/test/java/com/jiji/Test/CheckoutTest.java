package com.jiji.Test;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.jiji.base.BaseTest;
import com.jiji.listener.TestListener;
import com.jiji.page.CartPage;
import com.jiji.page.CheckoutPage;
import com.jiji.page.InventoryPage;
import com.jiji.page.LoginPage;

@Listeners(TestListener.class)
public class CheckoutTest extends BaseTest{
	
	@Test
	public void test() {
	LoginPage login=new LoginPage(driver,wait);
	login.login();
	InventoryPage inventory=new InventoryPage(driver,wait);
	inventory.addProductToCart("Sauce Labs Backpack");
	inventory.addProductToCart("Sauce Labs Bike Light");
	inventory.addProductToCart("Sauce Labs Onesie");
	inventory.clickCart();
	CartPage cart=new CartPage(driver,wait);
	cart.remove("Sauce Labs Backpack");
	 System.out.println("Before checkout: " + driver.getCurrentUrl());
	cart.clickCheckout();
	 wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
	    System.out.println("After checkout: " + driver.getCurrentUrl());
	CheckoutPage checkout=new CheckoutPage(driver,wait);
	checkout.enterFirstName("jiji");
	checkout.lastname("raj");
	checkout.postalcode("787979");
	checkout.clickContinue();
	}

}
