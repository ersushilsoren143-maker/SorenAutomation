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

public class ReadAnExcel2 {

	public static void main(String[] args) throws IOException, Exception {
	FileInputStream fis=new FileInputStream("/home/lab-01-02/Documents/SushilExcelSheet/Untitled 1.xlsx");
	XSSFWorkbook work=new XSSFWorkbook(fis);// xml spread sheet format workbook
	XSSFSheet sheet=work.getSheet("Sheet1");
	for(int i=1;i<=7;i++)
	{
		XSSFRow row=sheet.getRow(i);
		XSSFCell search=row.getCell(0);
	//	System.out.println(search);
		
	    WebDriver w=new ChromeDriver();
	   w.manage().window().maximize();
	  //  w.get("https://www.flipkart.com/");
	    w.get("https://www.tirabeauty.com/");
	    Thread.sleep(1000);
	   // w.findElement(By.name("q")).sendKeys(search.toString(),Keys.ENTER);
	    
	    w.findElement(By.id("search")).sendKeys(search.toString(),Keys.ENTER);
	    System.out.println(search);
	    Thread.sleep(1000);
	    w.quit();
		
		
	}
	}

}
