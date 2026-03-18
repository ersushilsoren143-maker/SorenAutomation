package com.hotstarRepo;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HotStarRepo {
	
	public HotStarRepo(WebDriver w) {
		PageFactory.initElements(w, this);
	}
	
	@FindBy(css="i[class=\"icon-search-line soul-icon NAV_ICON_FONT_SIZE\"]")
	private WebElement searchIcon;
	
	@FindBy(id="searchBar")
	private WebElement searchTextBox;
	
	@FindBy(css="i[class=\"icon-close soul-icon text-white ICON_FONTSIZE_05\"]")
	private WebElement crossBtn;
	
	public void searchIcon() {
		searchIcon.click();
	}
	public void searchTextBox(String searchMovie) {
		searchTextBox.sendKeys(searchMovie);
	}
	
	public void crossBtn() {
		crossBtn.click();
	}

}
