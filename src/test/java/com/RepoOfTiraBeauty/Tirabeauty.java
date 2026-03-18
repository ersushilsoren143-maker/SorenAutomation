package com.RepoOfTiraBeauty;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tirabeauty {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("./src/test/resources/TiraBeauty.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for(int i=1;i<=4;i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell testSteps=row.getCell(2);
			String[] mteststeps=testSteps.toString().split("[0-9]\\.");
			WebDriver w=null;
			RepoOfTiraBeauty repo=null;
			for (String teststep : mteststeps) {
				if(teststep.trim().equalsIgnoreCase("Launch an chrome Browser")) {
					w=new ChromeDriver();
					repo = new RepoOfTiraBeauty(w);
				}else if(teststep.trim().equalsIgnoreCase("Navigate to tira beauty")){
					Thread.sleep(2000);
					w.navigate().to("https://www.tirabeauty.com/");
				}
				else if(teststep.trim().equalsIgnoreCase("Enter product name in search textbox")) {
					Thread.sleep(2000);
					repo.searchTextBox();
				}
				else if(teststep.trim().equalsIgnoreCase("Submit search data")) {
					Thread.sleep(2000);
					repo.submitSearchData();
				}
				else if(teststep.trim().equalsIgnoreCase("Click on men categorie")) {
					Thread.sleep(2000);
					repo.clickOnMen();
				}
				else if(teststep.trim().equalsIgnoreCase("hover on men categorie")) {
					Thread.sleep(2000);
					repo.hoverOnMen();
				}
				else if(teststep.trim().equalsIgnoreCase("click on hair oil")) {
					Thread.sleep(2000);
					repo.clickOnHairOil();
				}
				else if(teststep.trim().equalsIgnoreCase("Click on cart icon")) {
					Thread.sleep(2000);
					repo.cartIcon();
				}
				else if(teststep.trim().equalsIgnoreCase("close the chrome browser")) {
					Thread.sleep(2000);
					w.quit();
				}
				
				
				
			}
			
		}
	}

}
