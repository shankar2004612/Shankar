package com.ecommerce.basetest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserfactory.browsermanager;
import com.ecommerce.pages.loginpage;
import com.ecommerce.utils.AccessPropertyFiles;
public class BaseTest  {
	private WebDriver driver;
	protected loginpage lp;
    private	AccessPropertyFiles propFile;
	
      @BeforeMethod
		public void precondition() throws IOException {
		browsermanager manager = new browsermanager();
		 driver = manager.browserinit("CHROME");
		 driver.manage().window().maximize();
		 propFile = new AccessPropertyFiles();
		   String wait = propFile.prop.getProperty("minwait");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(wait)));
		 
		 driver.manage().deleteAllCookies();
		 String url = propFile.prop.getProperty("testUrl");
		driver.get(url);
		 
		 // driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
		 lp = new loginpage(driver);
	}
	 
	 
	 
	 
	 
	 
		@AfterMethod
		public void postcondiion() {
			driver.quit();
	}
}
