import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDemo {
	
	static WebDriver driver;
	
	@BeforeTest
	public void before_test()
	{
		System.out.println("first software testing program");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/login");
	}

	@Test(dataProvider = "getData")
	public void login(String username, String password) throws InterruptedException
	{
		System.out.println(username + "  " + password);
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		
		driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.className("ico-logout")).click();
		Thread.sleep(500);
		driver.findElement(By.className("ico-login")).click();
	}
	
	@DataProvider
	public Object[][] getData()
	{
		return new Object[][] {
			{"rppp12@gmail.co.in", "123456"},
			{"rppp11@gmail.co.in", "123456"},
			{"rppp10@gmail.co.in", "123456"}
		};
	}
	
}
