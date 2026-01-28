package com.ecommerce.login;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.basetest.BaseTest;
import com.ecommerce.pages.loginpage;

public class loginfromtest  extends BaseTest{
//	WebDriver driver;
//	loginpage lp;	
//	@BeforeMethod
//	public void precondition() {
//		driver = new ChromeDriver();
//		driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
//		lp = new loginpage(driver);
//
//	}
	@Test
	public void emptyfields() {
		lp.dologin(" ", " ");
	}
	@Test
	public void invalidemail() {
		lp.enteremailvalue("suman");
		lp.enterpswvalue("suman@123");
	}
}
