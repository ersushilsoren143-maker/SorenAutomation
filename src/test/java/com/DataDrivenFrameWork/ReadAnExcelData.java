package com.DataDrivenFrameWork;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAnExcelData {
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("/home/lab-01-02/Documents/SushilExcelSheet/Untitled 1.xlsx");
		XSSFWorkbook work=new XSSFWorkbook(fis);
		XSSFSheet sheet=work.getSheet("Sheet1");
		for(int i=1;i<=7;i++) {
			XSSFRow row=sheet.getRow(i);
			XSSFCell search=row.getCell(0);
			System.out.println(search);
		}
	}

}
