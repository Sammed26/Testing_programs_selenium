package com;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaitDemo {
	
	public static void main(String[] args)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://softwaretestingplace.blogspot.com/2017/02/selenium-fluent-wait.html");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[@id=\"post-body-5280210221385817166\"]/div[1]/button")).click();
		
		FluentWait<WebDriver> fwait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(15))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
		WebElement msgboxelement = fwait.until(new Function<WebDriver, WebElement>(){

			@Override
			public WebElement apply(WebDriver arg0) {
				System.out.println("inside apply method");
				
				WebElement msgbox = driver.findElement(By.xpath("//*[@id=\"demo\"]"));
				String text = msgbox.getText();
				
				if(text.equalsIgnoreCase("Software Testing Material - DEMO PAGE"))
				{
					System.out.println("element with given text appeared");
					return msgbox;
				}
				return null;
			}
		});
		
		System.out.println(msgboxelement);
		
	}
	
}
