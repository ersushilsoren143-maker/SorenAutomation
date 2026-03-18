package com.TestNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

public class TestNgFeaturesDemo {
	
	@Test(priority = 3, invocationCount = 2, enabled=false)
	public void chrome() {
		WebDriver w=new ChromeDriver();
		w.get("https://www.google.com");
	}

	@Test (priority = 1, invocationCount = 3)
	public void facebook() {
		WebDriver w=new ChromeDriver();
		w.get("https://www.facebook.com");
	}
	
	

}
