package com;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) throws InterruptedException
	{
		/*
		 	1) Manual Testing	 
		 */
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\154.0.8037.92 chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://facebook.com");
		
		String title = driver.getTitle();
		System.out.println("title = "+ title);
		
		// getCurrentUrl()
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		// getPageSource()
		String html_code = driver.getPageSource();
//		System.out.println(html_code);
		
		// getWindowHandle()
		String window_handle = driver.getWindowHandle();
		System.out.println("window handle = " + window_handle);
		
		// getWindowHandles()
		Set<String> window_handles = driver.getWindowHandles();
		System.out.println("window handles = " + window_handles);
		
		// findElement(locators)
		driver.findElement(By.xpath("//input[@id = '_R_c9l6neappb6amH1_']")).sendKeys("sam@gmail.com");
		
		// findElements(locator)
		// returns multiple element at a time
		// List<WebElement> elements = driver.findElements(null);
		List<WebElement> inputs = driver.findElements(By.xpath("//input"));
		for(int i = 0; i<inputs.size(); i++)
		{
			System.out.println(inputs.get(i));
		}
		
		// driver.manage()
		
		// driver.navigate()
//		driver.navigate().to("https://flipkart.com");
//		Thread.sleep(2000);
//		driver.navigate().back();
//		Thread.sleep(2000);
//		driver.navigate().forward();
		
		
//		driver.close();  // closes the current opened window
//		driver.quit();   // closes all opened windows
		
//		driver.switchTo().
		
		/*
		 // locators
		  1) id
		  	- By.id('id_attribute_value')
		  	- driver.findElement(By.id('id_attribute_value'))
		 
		 	2) classNmae
		 	- By.className("class")
		 	- driver.findElement(By.className('classname'))
		 	
		 	3) name
		 	- By.name("name_attribute_value")
		 	- driver.findElement(By.name("name_attribute_vallue"))
		 	
		 	4) tagname
		 	- By.tagname("tagname")
		 	- driver.findElement(By.tagName("tagname"))
		 
		 	5) linkText
		 	- <a href="https://facebook.com">click here</a>
		 	- By.linkText("click here")
		 	- driver.findElement(By.linkText("click here"))
		 
		 	6) partialLinkText
		 	- <a href="https://facebook.com">click here</a>
		 	- By.partialLinkText("click h")
		 	driver.findElement(By.partialLinkText("click h"))
		 
		 */
		
		// by id
//		driver.findElement(By.id("_R_cdl6neappb6amH1_")).sendKeys("how are you");
		
		// by name
		driver.findElement(By.name("pass")).sendKeys("this is by name");
		
		
		// click on login by classname
//		driver.findElement(By.className("x1xila8y")).click();
		
		// click on forgot password by link text
//		driver.findElement(By.linkText("Forgotten password?")).click();
		
		
		// click on forgot password by partial link text
		driver.findElement(By.partialLinkText("Forgotten")).click();
		
		
		
	}
	
	
}

