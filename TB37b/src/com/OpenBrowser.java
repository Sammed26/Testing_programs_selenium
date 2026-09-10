package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args)
	{
		System.out.println("hello");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\151.0.7922.34 chromedriver-win64\\chromedriver-win64/chromedriver.exe");
	
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://facebook.com");
	
	}
	
}
