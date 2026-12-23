import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoTest {

	public static void main(String[] args)
	{
		System.out.println("first software testing program");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (4)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://facebook.com");
		
		// passing username to facebook.com site
		driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys("OJTTestingSession");
		
		// passing password to facebook.com site
		driver.findElement(By.name("pass")).sendKeys("hellohowareyou");
		
		// clicking on login button
		driver.findElement(By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div")).click();d
		
	}
	
}
