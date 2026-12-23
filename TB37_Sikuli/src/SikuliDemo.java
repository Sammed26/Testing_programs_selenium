import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class SikuliDemo {

	public static void main(String args[]) throws FindFailed
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (6)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		System.out.println("chrome driver started");
		
		Screen sc = new Screen();
		
		Pattern email = new Pattern("S:\\CJC\\Testing\\sikuli\\facebook\\email.png");
		Pattern password = new Pattern("S:\\CJC\\Testing\\sikuli\\facebook\\password.png");
		
		sc.type(email, "sammedkoshti26@gmail.com");
		sc.type(password, "Sammed26");
		
				
	}
	
}
