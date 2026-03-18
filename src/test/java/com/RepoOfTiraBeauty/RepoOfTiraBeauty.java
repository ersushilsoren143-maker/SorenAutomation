package com.RepoOfTiraBeauty;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class RepoOfTiraBeauty {
	WebDriver w;
	public RepoOfTiraBeauty(WebDriver w) {
		
		this.w=w;
	}
	private By searchTextbox=By.id("search");
	private By men=By.linkText("Men");
	private By hairOil=By.linkText("Hair Oil");
	private By cartIcon=By.cssSelector("a[class=\"wishlistIcon--biOBu\"]");
	
	public void searchTextBox(String search) {
		w.findElement(searchTextbox).sendKeys(search);
	}
	public void searchTextBox() {
		w.findElement(searchTextbox).sendKeys("Hair Oil",Keys.ENTER);
	}
	public void submitSearchData() {
		w.findElement(searchTextbox).sendKeys(Keys.ENTER);
	}
	
	public void clickOnMen() {
		w.findElement(men).click();
	}
	public void hoverOnMen() {
		Actions act=new Actions(w);
		WebElement me=w.findElement(men);
		act.moveToElement(me).perform();
	}
	
	public void clickOnHairOil() {
		w.findElement(hairOil).click();
	}
	public void cartIcon() {
		w.findElement(cartIcon).click();
	}
}
