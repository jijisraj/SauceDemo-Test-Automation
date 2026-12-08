package com.jiji.Test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.jiji.base.BaseTest;
import com.jiji.listener.TestListener;
import com.jiji.page.LoginPage;
import com.jiji.utils.PropertyUtils;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest{
	
	@Test
	public void login(){
		LoginPage login=new LoginPage(driver,wait);
		login.login();
		Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
	}

}
