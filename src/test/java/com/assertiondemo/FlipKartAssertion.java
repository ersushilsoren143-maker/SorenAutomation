package com.assertiondemo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class FlipKartAssertion {
	
	
	@Test
	public void flipkartAssertion() throws InterruptedException {
		WebDriver w=new ChromeDriver();
		
		w.get("https://www.flipkart.com");
		Thread.sleep(2000);
		
		
		SoftAssert soft=new SoftAssert();
		
		w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
		
		w.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys("Mobile", Keys.ENTER);
		
		
		String expectedTitle="Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
	
		String actualTitle=w.getTitle();
		
		
		soft.assertEquals(actualTitle, expectedTitle);
		
		
		String expectedElement="Filter";
		String actualElement=w.findElement(By.cssSelector("div[class=\"UHMz4K\"]")).getText();
		
		
		soft.assertEquals(actualElement, expectedElement);
		
		Thread.sleep(2000);
		
		w.quit();
		soft.assertAll();
	}

}
