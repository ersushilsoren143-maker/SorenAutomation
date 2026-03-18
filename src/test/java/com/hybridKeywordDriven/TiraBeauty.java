package com.hybridKeywordDriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.RepoOfTiraBeauty.RepoOfTiraBeauty;

public class TiraBeauty {
	


	public static void main(String[] args) throws IOException, InterruptedException {
		
		
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TiraBeauty2.xlsx");
	//	log.info("File has totally input");
		
		XSSFWorkbook work=new XSSFWorkbook(fis);
	//	log.info("XSSFWorkbook has created..");
		
		XSSFSheet sheet=work.getSheet("Sheet1");
	//	log.info("XSSFSheet has generated...");
		for (int i = 1; i <=4; i++) {
			
			XSSFRow row=sheet.getRow(i);
		//	log.info("XSSFRow getting row Value"+row);
			
			XSSFCell Testdatas=row.getCell(3);
		//	log.info("XSSFCell TestDataS get the data from test Data Column->"+Testdatas);
			
			DataFormatter dt=new DataFormatter();
			String[] testdata=dt.formatCellValue(Testdatas).split(",");
			for (String td : testdata) {
			//	log.info("Capturing the testData:->"+td);
				
				XSSFCell TestSteps=row.getCell(2);
				//log.info("XSSFCell TestSteps data are receiving:->"+TestSteps);
				
				String[] teststep=TestSteps.toString().split("[0-9]\\.");
				WebDriver w=null;
				RepoOfTiraBeauty repo=null;
				Logger log=LogManager.getFormatterLogger();
				for(String ts : teststep) {
				//	log.info("TestStep Data Gathering:->"+ts);
					
					if(ts.trim().equalsIgnoreCase("Launch an chrome Browser")) {
						w=new ChromeDriver();
						log.info("Launched the Chrome browser");
						
						repo = new RepoOfTiraBeauty(w);
						log.info("Initialized the site for TiraBeauty");
						
					}else if(ts.trim().equalsIgnoreCase("Navigate to tira beauty")){
						
						Thread.sleep(2000);
						w.navigate().to("https://www.tirabeauty.com/");
						log.info("Navigate to tira beauty");
					}
					else if(ts.trim().equalsIgnoreCase("Enter product name in search textbox")) {
						Thread.sleep(2000);
						repo.searchTextBox(td);
						log.info("Enter product name in search textbox");
					}
					else if(ts.trim().equalsIgnoreCase("Submit search data")) {
						Thread.sleep(2000);
						repo.submitSearchData();
						log.info("Submit search data");
					}
					else if(ts.trim().equalsIgnoreCase("Click on men categorie")) {
						Thread.sleep(2000);
						repo.clickOnMen();
						log.info("Click on men categorie");
					}
					else if(ts.trim().equalsIgnoreCase("hover on men categorie")) {
						Thread.sleep(2000);
						repo.hoverOnMen();
						log.info("hover on men categorie");
					}
					else if(ts.trim().equalsIgnoreCase("click on hair oil")) {
						Thread.sleep(2000);
						repo.clickOnHairOil();
						log.info("click on hair oil");
						
					}
					else if(ts.trim().equalsIgnoreCase("Click on cart icon")) {
						Thread.sleep(2000);
						repo.cartIcon();
						log.info("Click on cart icon");
					}
					else if(ts.trim().equalsIgnoreCase("close the chrome browser")) {
						Thread.sleep(2000);
						w.quit();
						log.info("Close the chrome browser");
						
					}
					
					
				}
				
			}
			
		}

	}

}
