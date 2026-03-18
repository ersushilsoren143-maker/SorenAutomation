package com.testNgAnnotation;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class UsedAnnotationInFlipKart {
	
	ThreadLocal<WebDriver>w;

	
	
	
	@Parameters("sushil")
	@BeforeMethod
	public void launchAndNavigateToFlipKart(String browser) throws InterruptedException {
		w=new ThreadLocal<WebDriver>();
		
		if(browser.equalsIgnoreCase("chrome")) {
		w.set(new ChromeDriver());
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			w.set(new FirefoxDriver());
		}
		w.get().manage().window().maximize();
		w.get().get("https://www.flipkart.com");
		Thread.sleep(2000);
		try {
		w.get().findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
		}
		catch(Exception e) {
			
		}
	}
	
	@Test(priority = 1)
	public void clickCart() throws InterruptedException {
		Thread.sleep(2000);
		w.get().findElement(By.cssSelector("a[title=\"Cart\"]")).click();
	}
	
	@Test(priority = 2)
	public void searchTextBox() throws InterruptedException {
		Thread.sleep(2000);
		w.get().findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("mobile");
	}
	
	@Test(priority = 3)
	public void searchIcon() throws InterruptedException {
		Thread.sleep(2000);
		w.get().findElement(By.name("q")).sendKeys("mobile");
		Thread.sleep(2000);
		w.get().findElement(By.cssSelector("button[title=\"Search for Products, Brands and More\"]")).click();
	}
	
	
	@AfterMethod
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(2000);
		w.get().quit();
	}
	

}
