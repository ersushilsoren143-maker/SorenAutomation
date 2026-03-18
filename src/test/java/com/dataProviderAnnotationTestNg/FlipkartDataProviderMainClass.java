package com.dataProviderAnnotationTestNg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class FlipkartDataProviderMainClass {

	WebDriver w;
	
	Logger log;

	@BeforeMethod
	public void launchBrowser() {
		log=LogManager.getFormatterLogger();
		try{
			w = new ChromeDriver();
			log.info("Chrome Browser has launched ");
		}catch (Exception e) {
			log.error("Chrome browser has not been launched");
		}
		
		
		try{
			w.get("https://www.flipkart.com");
			log.info("Navigate to Flipkart site");
		}
		catch (Exception e) {
			log.error("Navigate failed to flipkart site");
		}
		
		try {
			Thread.sleep(2000);
			w.findElement(By.cssSelector("span[class=\"b3wTlE\"]")).click();
			
			log.info("Login button has been closed");
		} catch (Exception e) {

			log.warn("either login option is not display or element locatiing failed");
		}

	}

//	@Test(dataProviderClass = Data.class, dataProvider = "FlipKart Search")
//	public void search(String search) {
//		w.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys(search, Keys.ENTER);
//	}

	@Test(dataProviderClass = Data.class, dataProvider = "SearchWtihTitle")
	public void search(String searchs,String expectedTitle) throws InterruptedException {
		Thread.sleep(2000);
		w.findElement(By.cssSelector("input[name=\"q\"]")).sendKeys(searchs, Keys.ENTER);
		log.info("Enter the Search text box and search the product "+searchs+"and click the button by keyboard");
		Thread.sleep(2000);
	 Assert.assertEquals(w.getTitle(), expectedTitle);
		
	}
	@AfterMethod
	public void closeBrowser() {
		w.quit();
		
		log.info("Chrome browser has closed");
	}

}
