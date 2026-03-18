package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainClassForPageFactory {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver w=new ChromeDriver();
		w.manage().window().maximize();
		
		PageFactoryRepoOfBoat pf=new PageFactoryRepoOfBoat(w);
		w.get("https://www.boat-lifestyle.com/");
		
		Thread.sleep(3000);
		pf.SwitchtocountMeIFrame();
		
		Thread.sleep(3000);
		pf.textBox();
		
		Thread.sleep(3000);
		pf.addToProduct();
		
	

	}

}
