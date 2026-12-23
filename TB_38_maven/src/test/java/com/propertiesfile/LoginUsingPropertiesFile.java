package com.propertiesfile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginUsingPropertiesFile {

	@Test
	public void login() throws IOException
	{
		Properties pro = new Properties();
		FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
		pro.load(fis);
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (8)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String url = pro.getProperty("url");
		driver.get(url);
		
		driver.manage().window().maximize();
		
		
		
		String email = pro.getProperty("email");
		String password = pro.getProperty("password");
		
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
	}
	
}
