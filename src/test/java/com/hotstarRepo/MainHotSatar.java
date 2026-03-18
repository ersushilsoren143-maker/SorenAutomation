package com.hotstarRepo;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.RepoOfTiraBeauty.RepoOfTiraBeauty;


public class MainHotSatar {
	
	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("./src/test/resources/Hotstar.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for (int i = 1; i <=4; i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell Testdatas=row.getCell(3);
			DataFormatter dt=new DataFormatter();
			String[] testdata=dt.formatCellValue(Testdatas).split(",");
			for (String td : testdata) {
				System.out.println(td);
				XSSFCell TestSteps=row.getCell(2);
				String[] teststep=TestSteps.toString().split("[0-9]\\.");
				WebDriver w=null;
				HotStarRepo repo=null;
				for(String ts : teststep) {
					if(ts.trim().equalsIgnoreCase("Launch an chrome Browser")) {
						w=new ChromeDriver();
						repo = new HotStarRepo(w);
					}else if(ts.trim().equalsIgnoreCase("Navigate to hotstar")){
						Thread.sleep(2000);
						w.navigate().to("https://www.hotstar.com/");
					}
					else if(ts.trim().equalsIgnoreCase("Click on Search Icon")){
						Thread.sleep(2000);
						repo.searchIcon();
					}
					else if(ts.trim().equalsIgnoreCase("Enter the Movie Name")) {
						Thread.sleep(2000);
						repo.searchTextBox(td);
					}
					else if(ts.trim().equalsIgnoreCase("Click the Cross Button")) {
						Thread.sleep(2000);
						repo.crossBtn();
					}
					
					else if(ts.trim().equalsIgnoreCase("close the chrome browser")) {
						Thread.sleep(2000);
						w.quit();
					}
					
					
				}
				
			}
			
		}
		
		
		
		
		
		
//		for(int i=1;i<=4;i++) {
//			XSSFRow row=sheet.getRow(i);
//			XSSFCell testSteps=row.getCell(2);
//			String[] mteststeps=testSteps.toString().split("[0-9]\\.");
//			WebDriver w=null;
//			HotStarRepo repo=null;
//			for (String teststep : mteststeps) {
//				if(teststep.trim().equalsIgnoreCase("Launch an chrome Browser")) {
//					w=new ChromeDriver();
//					repo = new HotStarRepo(w);
//				}else if(teststep.trim().equalsIgnoreCase("Navigate to hotstar")){
//					Thread.sleep(2000);
//					w.navigate().to("https://www.hotstar.com/");
//				}
//				else if(teststep.trim().equalsIgnoreCase("Click on Search Icon")) {
//					Thread.sleep(2000);
//					repo.searchIcon();
//				}
//				else if(teststep.trim().equalsIgnoreCase("Enter the Movie Name")) {
//					Thread.sleep(2000);
//					repo.searchTextBox();
//				}
//				else if(teststep.trim().equalsIgnoreCase("Click the Cross Button")) {
//					Thread.sleep(2000);
//					repo.crossBtn();
//				}
//				
//				else if(teststep.trim().equalsIgnoreCase("close the chrome browser")) {
//					Thread.sleep(2000);
//					w.quit();
//				}
//				
//				
//				
//			}
//			
//		}
	}

}
