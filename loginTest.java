package com.p;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		page pg = new page(driver);
		pg.enterpassword("12345");
		pg.enterusername("ishwari");
		pg.clickonlogin(null);

	}

}
