package com.SauceDemoPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginSauceDemoTest {
	WebDriver driver;
	public  LoginSauceDemoTest(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(id = "user-name")
	WebElement Username;
	
	@FindBy(name = "password")
	WebElement Password;
	
	@FindBy(xpath = "//input[@id='login-button']")
	WebElement Login;
	
	public void login_EasyCal(String uname,String pass) {
		Username.sendKeys(uname);
		Password.sendKeys(pass);
		Login.click();
	}

}
