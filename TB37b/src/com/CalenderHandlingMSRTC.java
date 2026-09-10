package com;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderHandlingMSRTC {

	public static void main(String args[]) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://msrtc.maharashtra.gov.in/GeneralPages/Home.aspx");
		driver.manage().window().maximize();
		
		String day = "20";
		String month = "February";
		String year = "2027";
		String month_year_actual = month + " " + year;
		
		driver.findElement(By.xpath("//a[@class='rcCalPopup']")).click();
		
		for(int i = 1; i<=12; i++)
		{
			Thread.sleep(1000);
			WebElement month_year = driver.findElement(By.xpath("//td[@class='rcTitle']"));
			String month_year_text = month_year.getText();
			System.out.println(month_year_text);
			
			if(month_year_text.equalsIgnoreCase(month_year_actual))
			{
				break;
			}
			
			driver.findElement(By.xpath("//a[@class='rcNext']")).click();
		}
		
		List<WebElement> dates = driver.findElements(By.xpath("//table[@class='rcMainTable']/tbody/tr/td[not(contains(@class, 'rcOtherMonth'))]"));
		
		for(int i = 0; i<dates.size(); i++)
		{
			String curr_day = dates.get(i).getText();
			System.out.print(curr_day + " ");
			if(curr_day.equalsIgnoreCase(day))
			{
				dates.get(i).click();
				break;
			}
		}
		
		
		
		System.out.println("done");
	}
	
}
