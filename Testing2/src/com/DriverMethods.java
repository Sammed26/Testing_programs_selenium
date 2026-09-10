package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverMethods {
	public static void main(String[] args)
	{
		System.out.println("exploring driver methods");
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\91942\\\\Downloads\\\\chromedriver-win64 (1)\\\\chromedriver-win64\\\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");
		
		
		/*
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		System.out.println();
		
		System.out.println(driver.getPageSource());
		
		System.out.println(driver.getWindowHandle());
		
		System.out.println(driver.getWindowHandles());
//		Thread.sleep(2000);
		driver.navigate().to("https://myportfolio-s26.netlify.app");
//		Thread.sleep(2000);
		driver.navigate().back();
		*/
		
		
//		WebElement pass = driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div/div/div/div/div/div/div/div[3]/div/div/div/div/div/div/div/div/div[2]/form/div/div/div/div[2]/div/div/div/input"));
////		System.out.println(pass);
//		pass.sendKeys("sammed");
		
		
	}
}
