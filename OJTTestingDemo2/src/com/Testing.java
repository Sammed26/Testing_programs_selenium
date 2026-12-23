package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testing {

	public static void main(String[] args)
	{
		System.out.println("amazon site demo");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://amazon.com");
		
		driver.findElement(By.xpath("//[@id=\"twotabsearchtextbox\"]")).sendKeys("s25 ultra");
		
		driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		
	}
	
}
