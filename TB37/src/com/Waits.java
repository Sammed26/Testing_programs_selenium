package com;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {

	public static void main(String[] args) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		
//		driver.findElement(By.xpath("//button[@id = \"btn1\"]")).click();
		driver.findElement(By.xpath("//button[@id = \"btn2\"]")).click();
		
//		Thread.sleep(6000);
		
//		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		
		WebDriverWait ew = new WebDriverWait(driver, 15);
		ew.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@fdprocessedid=\"wxjr0g\"]")));
		
//		driver.findElement(By.xpath("//input[@id= \"txt1\"]")).sendKeys("cjc");
		driver.findElement(By.xpath("//input[@fdprocessedid=\"wxjr0g\"]")).sendKeys("hello");
		
		
	}
	
}
