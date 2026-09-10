package com;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.FluentWait;

import com.google.common.base.Function;

public class FluentWaitDemo {
	
	public static void main(String args[]) throws IOException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://softwaretestingplace.blogspot.com/2017/02/selenium-fluent-wait.html");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@class='post-body entry-content']/div[1]/button")).click();
		
		FluentWait<WebDriver> fwait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(15))
				.pollingEvery(Duration.ofSeconds(4))
				.ignoring(NoSuchElementException.class);
		
		fwait.until(new Function<WebDriver, WebElement>(){

			@Override
			public WebElement apply(WebDriver arg0) {
				System.out.println("checking condition");
				WebElement text_of_p = driver.findElement(By.xpath("//p[@id='demo']"));
				String text = text_of_p.getText();
				
				if(text.equalsIgnoreCase("Software Testing Material - DEMO PAGE"))
				{
					System.out.println("text found");
					return text_of_p;
				}
				
				return null;
			}
			
		});
		
		
		
		// taking screen shot
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("S:\\CJC\\Testing\\fluentwaitss.png");
		FileHandler.copy(src, dest);
		
	}
	
}
