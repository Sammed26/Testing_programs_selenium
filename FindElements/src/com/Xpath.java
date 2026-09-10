package com;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Function;

public class Xpath {
	public static void main(String[] args) throws InterruptedException
	{
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\91942\\\\Downloads\\\\chromedriver-win64 (1)\\\\chromedriver-win64\\\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://softwaretestingplace.blogspot.com/2017/02/selenium-fluent-wait.html");
		
		
		
		driver.manage().timeouts().pageLoadTimeout(10, TimeUnit.SECONDS);
		
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//*[@id=\"post-body-5280210221385817166\"]/div[1]/button")).click();
		
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(100))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		
		
		
		WebElement msg = wait.until(new Function<WebDriver, WebElement>()
				{
					@Override
					public WebElement apply(WebDriver t) {
						
						WebElement txt_ele = driver.findElement(By.id("demo"));
						
						System.out.println("fluent wait");
						
						String text_ele_txt = txt_ele.getText();
						
						if(text_ele_txt.equalsIgnoreCase("Software Testing Material - DEMO PAGE"))
						{
							System.out.println("inside if condition");
							return txt_ele;
						}
						
						return null;
					}
					
				});
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*Thread.sleep(2000);
		driver.findElement(By.id("reveal")).click();
		Thread.sleep(2000);
		
		WebDriverWait wd = new WebDriverWait(driver, 10);
		wd.until(ExpectedConditions.visibilityOfElementLocated(By.id("revealed")));
		
		
		
		driver.findElement(By.id("revealed")).sendKeys("sammed");
		
		*/
		
		
		
		
		/*
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement reveal_btn = driver.findElement(By.id("reveal"));
		System.out.println("after reavel btn found");
		WebElement adder_btn = driver.findElement(By.id("adder"));
		System.out.println("after wrong adder");
		WebElement adder_btn1 = driver.findElement(By.id("adder"));
		System.out.println("after correct adder");
		
		*/
		
		System.out.println("hello");
		
		
		
		
		
		
		
		
		
		
		
		/*System.out.println("before timeout");
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		WebElement email_input = driver.findElement(By.xpath("//input[@name=\"eail\"]"));
		System.out.print("after timeout");
		
		WebElement email_input = driver.findElement(By.xpath("//input[@name=\"email\"]"));
		email_input.sendKeys("sammed");
		
//		email_input.clear();
		
		// submit method
		// we.submit();
		
		String email_text = email_input.getText();
		System.out.println(email_text);
		System.out.println("hello ");
		
		
		// getAttributeValue()
		System.out.println(email_input.getAttribute("value"));
		
		
		
		
		// isSelected()
		// radio_btn.isSelected();
		
		// isDisplayed()
		boolean e_i_d = email_input.isDisplayed();
		System.out.println(e_i_d);
		
		// isEnabled()
		
		
		WebElement login_btn = driver.findElement(By.xpath("//div[@role='button']"));
		boolean l_b_e = login_btn.isEnabled();
		System.out.println(l_b_e);
		
//		login_btn.click();
		
		
		*/
		
	}
}
