package com.dataProviderAnnotationTestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EbayMainClass {
	WebDriver w;
	@BeforeMethod
	public void launchBrowser2() {
		w = new ChromeDriver();
		w.get("https://www.ebay.com/");

	}

	@Test(dataProviderClass = Data.class, dataProvider = "Ebay search")
	public void ebaySearch(String search) {
		w.findElement(By.id("gh-ac")).sendKeys(search, Keys.ENTER);
	}
	
	@AfterMethod
	public void closeBrowser() {
		w.quit();
	}


}
