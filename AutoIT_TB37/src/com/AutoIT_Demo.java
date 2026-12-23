package com;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoIT_Demo {

	/*
	 
	 Auto IT
	 	- open source automation tool that works with desktop applications
	 
	 
	 	inside c drive program files (86) autoit3 named folder is there
	 	2 things are important
	 		1) editor
	 			- SCiTE/SCiTE.exe
	 		2) finder tool
	 			- Au3info.exe
	 			
	 	ControlID = classname+Instance
	 
	 */
	
	public static void main(String args[]) throws IOException, InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/compress_pdf");
		
		
		driver.findElement(By.xpath("//a[@id='pickfiles']")).click();
		
		Thread.sleep(2000);
		
		Runtime.getRuntime().exec("S:\\CJC\\Testing\\AutoIT\\autoittb37.exe");
		
	}
	
}
