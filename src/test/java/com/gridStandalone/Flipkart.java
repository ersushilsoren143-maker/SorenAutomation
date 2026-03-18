package com.gridStandalone;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Flipkart {
	RemoteWebDriver w;
	
	
	@Parameters("browser")
	
	@BeforeMethod
	public void launchBrowser(String bro) {
		
	DesiredCapabilities dc=new DesiredCapabilities();
	dc.setPlatform(Platform.LINUX);
	dc.setBrowserName(bro);
	w=new RemoteWebDriver(dc);
	w.get("https://www.flipkart.com");
	
		
	}
	
	@Test
	public void search() throws InterruptedException {
		Thread.sleep(2000);
		w.findElement(By.name("q")).sendKeys("IPhone",Keys.ENTER);
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(2000);
		w.quit();
	}

}
