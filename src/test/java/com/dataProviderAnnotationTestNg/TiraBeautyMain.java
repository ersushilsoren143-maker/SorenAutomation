package com.dataProviderAnnotationTestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TiraBeautyMain {
	
	WebDriver w;
	
	@BeforeMethod
	public void launchChrome() {
		w=new ChromeDriver();
		w.manage().window().maximize();
		w.get("https://www.tirabeauty.com/");
	}
	
	@Test(dataProviderClass = Data.class, dataProvider ="SearchWtihTitleTiraBeauty" )
	public void search(String search, String expectedUrl) throws InterruptedException {
		Thread.sleep(2000);
		w.findElement(By.id("search")).sendKeys(search,Keys.ENTER);
		
		Thread.sleep(2000);
		Assert.assertEquals( w.getCurrentUrl(),expectedUrl);
		
	}
	
	@AfterMethod
	public void closeBroser() {
		w.quit();
	}
	
	
	

}
