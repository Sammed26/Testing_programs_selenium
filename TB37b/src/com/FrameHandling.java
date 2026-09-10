package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String args[])
	{
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		
		// entering into frame
		// 1) by webelement
//		WebElement framewe = driver.findElement(By.name("SingleFrame"));
//		driver.switchTo().frame(framewe);
		
		// 2) by index
//		driver.switchTo().frame(0);
		
		// 3) by name or id
//		driver.switchTo().frame("singleframe");  // by id
		driver.switchTo().frame("SingleFrame");  // by name
		
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("hello");
		
		// exiting from frame
		driver.switchTo().defaultContent();
		
	}
	
}
