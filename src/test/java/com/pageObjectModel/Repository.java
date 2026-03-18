package com.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class Repository {
	private WebDriver w;
	public Repository(WebDriver w) {
		this.w=w;
	}
	
private	By searchBox=By.id("search-box-input");
private	By product=By.cssSelector("a[class=\"dp-widget-link noUdLine hashAdded\"]");
private	By addToCard=By.id("add-cart-button-id");
	public void searchBox() {
		w.findElement(searchBox).sendKeys("Mobile",Keys.ENTER);
	}
	public void product() {
		w.findElement(product).click();
	}
	public void addToCard() {
		w.findElement(addToCard).click();
	}

}
