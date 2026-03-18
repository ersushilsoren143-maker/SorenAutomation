package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipKartPageFactoryMain {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver w=new ChromeDriver();
		w.manage().window().maximize();
		w.get("https://www.flipkart.com/");
		
		FlipkartPageFactoryRepo fk=new FlipkartPageFactoryRepo(w);
		
		Thread.sleep(2000);
		fk.searchIcon();
		
		Thread.sleep(2000);
		fk.clickCard();

	}

}
