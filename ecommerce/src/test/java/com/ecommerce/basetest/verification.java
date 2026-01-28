package com.ecommerce.basetest;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class verification extends BaseTest{
	

	@Test
	public void verifycart() {
		String expectedtext = "Cart";
		String actualtext = lp.fetchcarttext();
		Assert.assertEquals(expectedtext, actualtext);
		
	}

}



