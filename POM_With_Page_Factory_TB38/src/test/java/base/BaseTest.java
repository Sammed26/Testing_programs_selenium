package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	public static WebDriver driver;

	@BeforeMethod
	public void browser_setup()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (8)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	
	@AfterMethod
	public void browser_close()
	{
		driver.close();
	}
	
}
