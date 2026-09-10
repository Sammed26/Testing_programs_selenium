package com;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {
	
	public static void main(String args[])
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		
		driver.manage().timeouts().pageLoadTimeout(10, TimeUnit.SECONDS);
		
		driver.manage().window().maximize();
		
		// 1) page load timeout
			// wait until your webpage loads properly.
			// waits until max time if in between the page loads properly then it will continue execution
		
			
		// 2) Implicit wait
			// waits until the max time. if in between your elements are visible or you can able to find then 
			// then no issue it will continue execution.
			// if there exists an error in your program then this will wait for that max time before throwing that erros.
		
		// 3) Explicit wait
		// 4) Fluent wait
		
		// implicit wait
		/*
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.findElement(By.xpath("//button[@id='btn1']")).click();
		
		driver.findElement(By.xpath("//button[@id='txt1']")).sendKeys("good morning");
		*/
		
		
		// explicit wait
		driver.findElement(By.xpath("//button[@id='btn2']")).click();
		WebDriverWait ew = new WebDriverWait(driver, 50);
		ew.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='txt2']")));
		System.out.println("waiting for bus");
		driver.findElement(By.xpath("//input[@id='txt2']")).sendKeys("hello");
		
	}
	
}
