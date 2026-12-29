package com.p;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class page {

	WebDriver driver;
	
	page(WebDriver d)
	{
	   driver = d;
	}
	
	By username = By.id("username");
	By password = By.id("password");
	By button = By.id("submit");
	
	public void enterusername(String uname)
	{
		driver.findElement(username).sendKeys(uname);
	}

	public void enterpassword(String pass)
	{
		driver.findElement(password).sendKeys(pass);
	}

	public void clickonlogin(String login)
	{
		driver.findElement(button).click();
	}
}
