package com;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionDemo {

	public static void main(String args[]) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\91942\\\\Downloads\\\\chromedriver-win64 (5)\\\\chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(6000);
		
//		driver.manage().timeouts().implicitlyWait(6, TimeUnit.SECONDS);
		
		driver.manage().window().maximize();
		
		Actions ac = new Actions(driver);
		
		// click(webelement)
		// ac.click(WE).build().perform(); // WE = WebElement where you want to click
		
		// DoubleClick(webelement)
		WebElement doubleclickbtn = driver.findElement(By.xpath("//button[@id='doubleBtn']"));
		ac.doubleClick(doubleclickbtn).build().perform();
		
		// right click
		// contextClick(webelement)
		ac.contextClick(driver.findElement(By.id("rightBtn"))).build().perform();
		
		
		// sendKeys(webelement, "value")
//		ac.sendKeys(WE, "value").build().perform();
		
		
		// moveToElement(webelement)
		// used to hover on any element
		ac.moveToElement(driver.findElement(By.xpath("//div[@class='tooltip-container']"))).build().perform();
		
		
		// keyUp(webelement) |  keyDown(webelement)
		// used in options to go up and down
		
		//dragAndDrop(source, target)
		WebElement src = driver.findElement(By.id("dragItem"));
		WebElement dest = driver.findElement(By.id("dropZone"));
		ac.dragAndDrop(src, dest).build().perform();
		
		// clickAndHold(webelement)
		ac.clickAndHold(driver.findElement(By.id("handle_max")))
			.moveByOffset(200, 0)
			.release()
			.perform();
		
		// release(webelement)
		// used to release mouse on the particular webelement
		
		// build()
		// used to build the series of actions that we will be performing in future
		
		// perform()
		// used to perform/execute built actions
		
	}
	
}
