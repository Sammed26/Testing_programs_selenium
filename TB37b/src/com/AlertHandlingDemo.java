package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandlingDemo {

	public static void main(String args[]) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		driver.manage().window().maximize();
		
		// accepting the alert
		driver.findElement(By.xpath("//a[@id='alert']")).click();
		Thread.sleep(2000);
		String alert_text = driver.switchTo().alert().getText();
		System.out.println(alert_text);
		driver.switchTo().alert().accept();
		
		// dismissing an alert
		driver.findElement(By.xpath("//a[@id='confirm']")).click();
		Thread.sleep(2000);
		alert_text = driver.switchTo().alert().getText();
		System.out.println(alert_text);
		driver.switchTo().alert().dismiss();
		
		// sending value to alert
		driver.findElement(By.xpath("//a[@id='prompt-with-default']")).click();
		alert_text = driver.switchTo().alert().getText();
		System.out.println(alert_text);
		driver.switchTo().alert().sendKeys("hello");
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
	}
	
}
