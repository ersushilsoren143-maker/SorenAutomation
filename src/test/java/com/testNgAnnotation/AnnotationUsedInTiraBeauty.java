package com.testNgAnnotation;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationUsedInTiraBeauty {

	WebDriver w;
	
	@BeforeMethod
	public void launchAndNavigateToTiraSite() {
		w=new ChromeDriver();
		w.manage().window().maximize();
		w.get("https://www.tirabeauty.com/");
	}
	
	@Test
	public void clickCart() throws InterruptedException {
		Thread.sleep(2000);
		w.findElement(By.cssSelector("div[class=\"searchBox--uTsKi\"]")).click();
	}
	
	@Test(priority = 1)
	public void searhTextBox() throws InterruptedException {
		Thread.sleep(2000);
		w.findElement(By.cssSelector("input[id=\"search\"]")).sendKeys("Hair Oil");
	}
	
	@Test(priority = 2)
	public void interProductInSearchTextBox() throws InterruptedException {
		Thread.sleep(2000);
		w.findElement(By.id("search")).sendKeys("Hair Oil",Keys.ENTER);
	}
	
	@AfterMethod
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(2000);
		w.quit();
	}

}
