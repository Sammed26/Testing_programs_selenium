package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		
	
		driver.get("S:\\programs\\html_and_css_codes\\form.html");
		
		WebElement firstname = driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]"));
		
		firstname.sendKeys("hello how are you");
		Thread.sleep(2000);
//		firstname.clear();
//		String firstname_value = firstname.getText();
//		System.out.println(firstname_value);
		
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("hello");
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("sam@gmail.com");
		
		
//		System.out.println(driver.findElement(By.xpath("/html/body/form/p[1]")).getText());
		
		
		WebElement gender_male = driver.findElement(By.id("Male"));
		gender_male.click();
		WebElement gender_female = driver.findElement(By.id("Female"));
		
		driver.findElement(By.name("country")).click();
		
		WebElement submit_btn = driver.findElement(By.xpath("//input[@type='submit']"));
//		submit_btn.click();
		System.out.println(gender_female.isSelected());
		System.out.println(gender_male.isDisplayed());
		System.out.println(gender_male.isEnabled());

		submit_btn.submit();
		
		
		
		
		
		// c"jc
//		String str = "c\"jc";
//		
//		
//		driver.get("https://myportfolio-s26.netlify.app/");
//		System.out.println("after opening site");
//		
//		System.out.println(driver.findElement(By.xpath("//div[@class=\"first-intro\"]")).isDisplayed());
		
	}
	
}
