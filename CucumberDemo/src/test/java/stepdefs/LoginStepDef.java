package stepdefs;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {
	
	WebDriver driver;
	
	@Given("Open Browser and navigate to login page")
	public void openBrowser()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (6)\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.manage().window().maximize();
	}
	
	@When("User enters the login email as {string}")
	public void pass_email(String email) throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(email);
		Thread.sleep(2000);
	}
	
	@And("User enters the login password as {string}")
	public void pass_password(String password) throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		Thread.sleep(2000);
	}
	
	@And("User clicks on login button")
	public void click_on_login()
	{
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
	
	@Then("Login successful")
	public void login_succcess()
	{
		String login_text = driver.findElement(By.xpath("//h2[@class='topic-html-content-header']")).getText();
		Assert.assertEquals("Welcome to our store", login_text);
	
	}
}
