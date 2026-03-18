package com.pageObjectModel;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlipkartPageFactoryRepo {
	
	
	
	public FlipkartPageFactoryRepo(WebDriver w) {
		PageFactory.initElements(w, this);
		
	}

	@FindBy(name="q")
	private WebElement searchIcon;
	
	@FindBy(css="svg[class=\"v_7pKG\"]")
	private WebElement cartClick;
	
	public void searchIcon() {
		searchIcon.sendKeys("Mobile",Keys.ENTER);
	}
	
	public void clickCard() {
		cartClick.click();
	}
}
