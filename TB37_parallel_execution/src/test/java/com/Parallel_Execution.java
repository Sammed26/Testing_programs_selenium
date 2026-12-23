package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Parallel_Execution {

	@Test
	public void openInChrome()
	{
		System.out.println("inside chrome browser test method "  + Thread.currentThread().getId());
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void openInEdge()
	{
		System.out.println("inside Edge browser test method "  + Thread.currentThread().getId());
		System.setProperty("webdriver.edge.driver", "C:\\Users\\91942\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("inside beforeMethod " + Thread.currentThread().getId());
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("inside afterMethod " + Thread.currentThread().getId());
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("inside beforeSuite " + Thread.currentThread().getId());
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("inside afterSuite " + Thread.currentThread().getId());
	}
	
}
