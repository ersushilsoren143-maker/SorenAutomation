package com.pageObjectModel;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageFactoryRepoOfBoat {
	
	 WebDriver w;
	public PageFactoryRepoOfBoat(WebDriver w) {
		
		PageFactory.initElements(w, this);
		
		this.w=w;
	}
	
	@FindBy(css="div[class=\"search-icon hidden-desk\"]")
	private WebElement textBox;
	
	@FindBy(css="iframe[title=\"Order Form_Shopify\"]")
	private WebElement countMeIFrame;
	
	@FindBy(css="button[aria-label=\"Count me in!\"]")
	 private WebElement countMe;
	
	
	@FindBy(linkText = "Airdopes 181 Pro")
	private WebElement addToProduct;
	
	
	
	
	public void textBox() {
		
		Actions act=new Actions(w);
		act.moveToElement(textBox).click().sendKeys("Airdops").perform();
		
	}
	
	public void SwitchtocountMeIFrame() {
		WebDriverWait wd=new WebDriverWait(w, Duration.ofSeconds(30));
		wd.until(ExpectedConditions.visibilityOf(countMeIFrame));
		w.switchTo().frame(countMeIFrame);
		countMe.click();
		w.switchTo().parentFrame();
		
	}
	
	public void addToProduct() {
		addToProduct.click();
	}
	

}
