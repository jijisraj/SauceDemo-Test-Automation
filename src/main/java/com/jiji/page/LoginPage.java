package com.jiji.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.jiji.base.BasePage;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver,WebDriverWait wait) {
		super(driver,wait);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id="login_credentials")
	private WebElement username;
	
	
	@FindBy(className="login_password")
	private WebElement password;
	
	
	@FindBy(id="user-name")
	private WebElement usernameAdd;
	
	@FindBy(id="password")
	private WebElement passwordAdd;
	
	@FindBy(id="login-button")
	private WebElement login;
	
	public void login() {
		String user=username.getText();
		String[]users=user.split("\\n");
		usernameAdd.sendKeys(users[3].trim());
		System.out.println("username"+users[3].trim());
        String pass=password.getText();
		String[]passW=pass.split("\\n");
		passwordAdd.sendKeys(passW[1].trim());
		System.out.println("password"+passW[1].trim());
		login.click();
	}
	
}
