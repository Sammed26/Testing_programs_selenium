package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderHandling {
	public static void main(String[] args) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");		
		WebDriver driver = new ChromeDriver();
		driver.get("https://msrtc.maharashtra.gov.in/GeneralPages/Home.aspx");
		
		driver.manage().window().maximize();
		
		String day = "26";
		String month = "december";
		String year = "2026";
		String month_year = month + " " + year;
		
		driver.findElement(By.xpath("//a[@title='Open the calendar popup.']")).click();
		
		for(int i = 1; i<=12; i++)
		{
			Thread.sleep(1000);
			WebElement curr_month_we = driver.findElement(By.xpath("//td[@id='ctl00_ContentPlaceHolder1_rdpcheckIn_calendar_Title']"));
			String curr_month_str = curr_month_we.getText();
			
			if(curr_month_str.equalsIgnoreCase(month_year))
			{
				break;
			}
			driver.findElement(By.xpath("//a[@class='rcNext']")).click();
		}
		
		String specific_row = "//table[@class=\"rcMainTable\"]/tbody/tr[";
		
		boolean date_found = false;
		for(int i= 1; i<=6; i++)
		{
			WebElement dates_row = driver.findElement(By.xpath(specific_row + i + "]"));
//			System.out.println(dates_row.getText());
			
			for(int j = 1; j<=7; j++)
			{
				WebElement that_day = driver.findElement(By.xpath(specific_row + i + "]/td[" + j + "]" + "/a"));
//				WebElement that_day = driver.findElement(By.xpath(specific_row + i + "]/td[not(contains(@class, 'rcOtherMonth'))][" + j + "]" + "/a"));
//				System.out.print(that_day.getText() + " ");
				if(that_day.getText().equalsIgnoreCase(day))
				{
					that_day.click();
					date_found = true;
					break;
				}
			}
			if(date_found== true)
			{
				break;
			}
			
		}
		
		
		
		System.out.println("done");
	}
}
