package com.DataDrivenFrameWork;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TwoDReadDataFromExcel {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/RecordData.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		XSSFRow row=sheet.getRow(1);
		XSSFCell search=row.getCell(1);
		//System.out.println(search);
		String[] testData=search.toString().split(",");
		
		for (String td : testData) {
			  WebDriver w=new ChromeDriver();
			   w.manage().window().maximize();
			   w.get("https://www.flipkart.com/");
			   
			    Thread.sleep(1000);
			   // w.findElement(By.name("q")).sendKeys(search.toString(),Keys.ENTER);
			    
			    w.findElement(By.name("q")).sendKeys(td,Keys.ENTER);
			   
			    Thread.sleep(1000);
			    w.quit();
				
			
		}

	}

}
