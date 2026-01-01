package com.SauceDemoTestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.SauceDemoPages.LoginSauceDemoTest;

import library.Reusability;
import utility.Helper;

public class VerifyLoginSauceDemoTest {
	public WebDriver driver;
	@Test
	public void CheckValidUser() {
		WebDriver driver = Helper.startBrowser("chrome", "https://www.saucedemo.com/");
		Reusability.capturesscreenshot(driver,"Step1. Login to PracticeTestAutomation Application");
		LoginSauceDemoTest loginSauceDemo = PageFactory.initElements(driver,LoginSauceDemoTest.class);
		loginSauceDemo.login_EasyCal("8076995880", "gautam");
		
		Reusability.capturesscreenshot(driver,"Step2. Logout to  Application");
		
//	    driver = Helper.startBrowser("FF", "https://www.saucedemo.com/");
//		Reusability.capturesscreenshot(driver,"Step1. Login to PracticeTestAutomation Application");
//		LoginSauceDemoTest loginSauceDe = PageFactory.initElements(driver,LoginSauceDemoTest.class);
//		loginSauceDe.login_EasyCal("8076995880", "gautam");
//		
//		Reusability.capturesscreenshot(driver,"Step2. Logout to  Application");
//		
//		driver = Helper.startBrowser("Edge", "https://www.saucedemo.com/");
//		Reusability.capturesscreenshot(driver,"Step1. Login to PracticeTestAutomation Application");
//		LoginSauceDemoTest loginSauceDem = PageFactory.initElements(driver,LoginSauceDemoTest.class);
//		loginSauceDem.login_EasyCal("8076995880", "gautam");
//		
//		Reusability.capturesscreenshot(driver,"Step2. Logout to  Application");	
  }
}
