package com.dataProviderAnnotationTestNg;

import org.testng.annotations.DataProvider;

public class Data {
	
	@DataProvider(name="FlipKart Search")
	public String[] search() {
		String[] arr= {"Pen","Book","Laptop","Mobile","AC","TubeLight","Shoes","Book"};
		
		return arr;
		
	}
	
	
	@DataProvider(name="Ebay search")
	public String[] ebaySearch() {
        String[] arr= {"Pen","Book","Laptop","Mobile","AC","TubeLight","Shoes","Book"};
		
		return arr;
	}
	
	
	@DataProvider(name="SearchWtihTitle")
	public String[][] searchs(){
		String[][] arr=new String[4][2];
		
		arr[0][0]="Mobile";
		arr[0][1]="Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		arr[1][0]="Laptop";
		arr[1][1]="Laptop- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		arr[2][0]="Ram";
		arr[2][1]="Ram- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		arr[3][0]="Tubelight";
		arr[3][1]="Tubelight- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		return arr;
		
		
		
	}
	

	@DataProvider(name="SearchWtihTitleTiraBeauty")
	public String[][] searchBeauty(){
		String[][] arr=new String[4][2];
		
		arr[0][0]="lipistic";
		arr[0][1]="https://www.tirabeauty.com/products/?q=lipistic";
		arr[1][0]="hair oil";
		arr[1][1]="https://www.tirabeauty.com/products/?q=hair%20oil";
		arr[2][0]="sampoo";
		arr[2][1]="https://www.tirabeauty.com/products/?q=sampoo";
		arr[3][0]="powder";
		arr[3][1]="https://www.tirabeauty.com/products/?q=powder";
		
		return arr;
		
		
		
	}

}
