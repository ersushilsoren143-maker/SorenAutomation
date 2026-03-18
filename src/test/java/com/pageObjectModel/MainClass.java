package com.pageObjectModel;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainClass {

	public static void main(String[] args) throws InterruptedException {
	

		WebDriver w=new ChromeDriver();
		Repository repo=new Repository(w);
		w.get("https://www.snapdeal.com/");
		
		Thread.sleep(2000);
		repo.searchBox();
		
		Thread.sleep(2000);
		
		repo.product();
		Thread.sleep(2000);
		
		String main=w.getWindowHandle();
		Set<String> childMain=w.getWindowHandles();
		for (String ch : childMain) {
			if(!ch.equals(childMain)) {
				w.switchTo().window(ch);
			}
			
		}
		Thread.sleep(2000);
		repo.addToCard();
		
		w.quit();
		
		
	}

}
