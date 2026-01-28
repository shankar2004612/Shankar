package com.ecommerce.pages;

import org.openqa.selenium.WebDriver;

public class verification extends loginpage  {
	
	public verification(WebDriver driver) {
		super(driver);
	}

	
	public void verifycart() {
		String expectedtext = "Cart";
		String actualtext = fetchcarttext();
		
	}

}
