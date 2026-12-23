package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	public static WebDriver driver;
	
	@BeforeMethod
	public void browserSetup()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (5)\\chromedriver-win64/chromedriver.exe");;
		
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com");
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.quit();
	}
	
}
