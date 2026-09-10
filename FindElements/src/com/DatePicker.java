package com;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
	
		driver.get("https://www.apsrtconline.in/oprs-web/guest/home.do?h=1");
	
		driver.manage().window().maximize();
		
		String my_month = "July";
		String my_date = "10";
		
		driver.findElement(By.name("txtJourneyDate")).click();
				
		for(int i = 0; i< 2; i++)
		{
			Thread.sleep(3000);
			if(driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div[1]/div/div/span[1]")).getText().contains(my_month))
			{
				Thread.sleep(3000);
				System.out.println(driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div[1]/div/div/span[1]")).getText());
				
				int total_days = driver.findElements(By.cssSelector("td[data-month=\"4\"]")).size();
				System.out.println(total_days);
				for(int j = 0; j<total_days; j++)
				{
					String day_val = driver.findElements(By.cssSelector("td[data-month=\"4\"]")).get(j).getText();
					if(day_val.equalsIgnoreCase(my_date))
					{
						driver.findElements(By.cssSelector("td[data-month=\"4\"]")).get(j).click();
						break;
					}
				}
				
				break;
			}
			else if(driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div[2]/div/div/span[1]")).getText().contains(my_month))
			{
				Thread.sleep(3000);
				System.out.println(driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div[2]/div/div/span[1]")).getText());
				
				String css_s = "td[data-month='" + (5 + i) + "'";
				System.out.println(css_s);
				int total_days = driver.findElements(By.cssSelector(css_s)).size();
				System.out.println(total_days);
				for(int j = 1; j<total_days; j++)
				{
					String day_val = driver.findElements(By.cssSelector(css_s)).get(j).getText();
					if(day_val.equalsIgnoreCase(my_date))
					{
						driver.findElements(By.cssSelector(css_s)).get(j).click();
						break;
					}
				}
				
				break;
			}
			
			driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div[2]/div/a")).click();
			
		}
		
		
	
	}
}
