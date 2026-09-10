package com;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String args[])
	{
		System.out.println("Opening browser");
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("S:\\programs\\html_and_css_codes\\form.html");
		
		/*
		String title = driver.getTitle();
		System.out.println("Title = " + title);
		
		String curr_url = driver.getCurrentUrl();
		System.out.println("Current URL = " + curr_url);
		
		String page_source = driver.getPageSource();
//		System.out.println(page_source);
		
		String window_handle = driver.getWindowHandle();
		System.out.println("window handle = " + window_handle);
		
		
		
		Set<String> window_handles = driver.getWindowHandles();
		System.out.println("window handle = " + window_handles);
		
		*/
		
		driver.manage().window().maximize();
		
		
//		String window_handle = driver.getWindowHandle();
//		System.out.println("window handle = " + window_handle);
		
		// by id

//		driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys("sammed26");
//		WebElement username = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
//		System.out.println(username);
//		username.sendKeys("sammed26");
//		
//		driver.findElement(By.name("pass")).sendKeys("sammed@26");
		
	}
	
}
