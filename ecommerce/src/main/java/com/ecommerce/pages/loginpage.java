package com.ecommerce.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class loginpage {
     private	WebDriver driver;
  final  private By emailtf = By.id("email");
  final  private  By pswtf = By.id("passwd");
  final  private  By sigbtn = By.id("SubmitLogin");
  
  //enement
  final private By carttext = By.xpath(("//a[@rel='nofollow'])[2]"));
  final private By womenele = By.xpath(("//a[@title='Women']"));
  final private By dressesele = By.xpath(("(//a[@title='Dresses'])[2]"));
  final private By tshirtele = By.xpath(("(//a[@title='T-shirts'])[2]"));
  final private By blogele = By.xpath(("//a[@title='Blog']"));
  final private By searchbtn = By.xpath(("(//button[@type='submit'])[1]"));
  final private By searchtext = By.xpath(("(//input[@type='text'])[1]"));
  
  
  public String fetchcarttext() {
	  String carttextvalue = driver.findElement(carttext).getText();
	  System.out.println("the text is"+carttextvalue);
	  return carttextvalue;
}
  public boolean verfywomenele() {  
	 return driver.findElement(womenele).isDisplayed();
  }
  public boolean verfydressesele() {
	 return driver.findElement(dressesele).isDisplayed();
  }
  public boolean verfytshirtele() {
		 return driver.findElement(tshirtele).isDisplayed();
	  }
  public boolean verfyblogele() {
		 return driver.findElement(blogele).isDisplayed();
	  }
  public boolean verfysearcrhbtn() {
	WebElement ele = driver.findElement(searchbtn);
	if(ele.isDisplayed()) {
		System.out.println("the search btn is dispalyed");	
		if(ele.isEnabled()) {
			System.out.println("the search btn is enabled");
			
	 }
		else {
			System.out.println("the ele is disabled");
		}
	}
	else {
		System.out.println("the search btn is not displayed");
	}
	return false;
	
	  }
  public boolean verifysearchtext() {
	return  driver.findElement(searchtext).isDisplayed();
  }
  
  
  
  
  
  
  
  
  
 
  
  
  
  
  
  
  
  
  
  
  public loginpage(WebDriver driver) {
	  this.driver = driver;
  }
  public void enteremailvalue(String emailvalue) {
	  driver.findElement(emailtf).sendKeys(emailvalue);
  }
  public void enterpswvalue(String pswvalue) {
	  driver.findElement(pswtf).sendKeys(pswvalue);
  }
  public void clicksihnbtn() {
	  driver.findElement(sigbtn).click();
  }
  public void dologin(String emailvalue,String pswvalue ) {
	  driver.findElement(emailtf).sendKeys(emailvalue);
	  driver.findElement(pswtf).sendKeys(pswvalue);
	  driver.findElement(sigbtn).click();

  }
}
